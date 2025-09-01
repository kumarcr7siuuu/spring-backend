package com.example.backend.security

import com.example.backend.model.RefreshTokenModel
import com.example.backend.model.farmerModel
import com.example.backend.repository.farmerRepo
import com.example.backend.repository.refreshTokenRepo
import org.bson.types.ObjectId
import org.springframework.http.HttpStatus
import org.springframework.http.HttpStatusCode
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import java.security.MessageDigest
import java.time.Instant
import java.util.Base64

data class loginRequest(val name: String, val phone: String)
data class tokenPair(val accessToken: String, val refreshToken: String)

@Service
class authService(
    private val jwtService: jwtService,
    private val farmerRepo: farmerRepo,
    private val hashEncoder: HashEncoder,
    private val refreshTokenRepo: refreshTokenRepo
){


    fun register(body: loginRequest): farmerModel {
        return farmerRepo.save(
            farmerModel(
                name = body.name,
                phone = hashEncoder.encode(body.phone)
            )
        )
    }
    fun login(body: loginRequest): tokenPair {
        val farmer = farmerRepo.findByName(body.name)
        if(farmer==null) throw ResponseStatusException(HttpStatus.UNAUTHORIZED)
        if (!hashEncoder.matches(body.phone,farmer.phone )) {
            throw BadCredentialsException("Invalid phone number")
        }
        val accessToken = jwtService.generateAccessToken(farmer.id?.toHexString())
        val refreshToken = jwtService.generateRefreshToken(farmer.id?.toHexString())

        storeRefreshToken(farmer.id, accessToken)

        return tokenPair(
            accessToken=accessToken,
            refreshToken=refreshToken
        )
    }

    private fun storeRefreshToken(userId: ObjectId?, rawRefreshToken: String) {
        val hashed = hashToken(rawRefreshToken)
        val expiryMs = jwtService.refreshTokenValidityMs
        val expiresAt = Instant.now().plusMillis(expiryMs)

        refreshTokenRepo.save(
            RefreshTokenModel(
                userId = userId,
                expiresAt = expiresAt,
                hashedToken = hashed
            )
        )
    }

    private fun hashToken(token: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(token.encodeToByteArray())
        return Base64.getEncoder().encodeToString(hashBytes)
    }

    @Transactional
    fun refresh(refreshToken: String): tokenPair {
        if(!jwtService.validateRefreshToken(refreshToken)) {
            throw ResponseStatusException(HttpStatusCode.valueOf(401), "Invalid refresh token.")
        }

        val userId = jwtService.getUserIdFromToken(refreshToken)
        val user = farmerRepo.findById(ObjectId(userId)).orElseThrow {
            ResponseStatusException(HttpStatusCode.valueOf(401), "Invalid refresh token.")
        }

        val hashed = hashToken(refreshToken)
        refreshTokenRepo.findByUserIdAndHashedToken(user.id, hashed)
            ?: throw ResponseStatusException(
                HttpStatusCode.valueOf(401),
                "Refresh token not recognized (maybe used or expired?)"
            )

        refreshTokenRepo.deleteByUserIdAndHashedToken(user.id, hashed)

        val newAccessToken = jwtService.generateAccessToken(userId)
        val newRefreshToken = jwtService.generateRefreshToken(userId)

        storeRefreshToken(user.id, newRefreshToken)

        return tokenPair(
            accessToken = newAccessToken,
            refreshToken = newRefreshToken
        )
    }

}