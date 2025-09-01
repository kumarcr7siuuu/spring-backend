package com.example.backend.repository

import com.example.backend.model.RefreshTokenModel
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository

interface refreshTokenRepo: MongoRepository<RefreshTokenModel, ObjectId> {
    fun findByUserIdAndHashedToken(userId: ObjectId?, hashedToken: String): RefreshTokenModel?
    fun deleteByUserIdAndHashedToken(userId: ObjectId?, hashedToken: String)
}