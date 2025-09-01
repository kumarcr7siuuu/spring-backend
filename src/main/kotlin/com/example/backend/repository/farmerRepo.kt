package com.example.backend.repository

import com.example.backend.model.farmerModel
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository

interface farmerRepo: MongoRepository<farmerModel, ObjectId> {
    fun findByName(name: String): farmerModel?
}