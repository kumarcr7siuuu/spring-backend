package com.example.backend.controller


import com.example.backend.security.*
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController




@RestController
@RequestMapping("/auth")
class AuthController(
    private val AuthService: authService
) {
    data class authRequest(
        val name: String,
        val phone: String)

    data class RefreshRequest(
        val refreshToken: String
    )

    @PostMapping("/register")
    fun register(
         @RequestBody body: loginRequest
    ) {
        val autParam= loginRequest(name=body.name, phone=body.phone)
        AuthService.register(autParam)
    }

    @PostMapping("/login")
    fun login(
        @RequestBody body: loginRequest
    ): tokenPair {
        val authRequest = loginRequest(body.name, body.phone)
        return AuthService.login(authRequest)
    }

    @PostMapping("/refresh")
    fun refresh(
        @RequestBody body: RefreshRequest
    ): tokenPair {
        return AuthService.refresh(body.refreshToken)
    }
}