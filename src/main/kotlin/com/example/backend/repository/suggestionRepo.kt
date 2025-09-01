package com.example.backend.repository

import com.example.backend.model.suggestionModel
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository

interface suggestionRepo:MongoRepository<suggestionModel, ObjectId> {
//    fun findAllByFarmeid(farmerid: ObjectId): List<suggestionModel>
}