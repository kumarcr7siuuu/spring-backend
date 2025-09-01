package com.example.backend.repository

import com.example.backend.model.order_requestModel
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository

interface orderRepo: MongoRepository<order_requestModel, ObjectId> {
//    fun findAllByCustomerId(customerId: String): List<order_requestModel>
//    fun findAllByOrderId(orderId: String): List<order_requestModel>
//    fun findAllByFarmerId(farmerId: String): List<order_requestModel>
}