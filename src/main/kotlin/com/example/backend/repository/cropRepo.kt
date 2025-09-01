package com.example.backend.repository

import com.example.backend.model.cropModel
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository

interface cropRepo: MongoRepository<cropModel, ObjectId> {
    fun findAllByFarmerid(farmerid: ObjectId): List<cropModel>
}