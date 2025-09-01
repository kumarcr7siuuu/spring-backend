package com.example.backend.model


import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "order_request")
data class order_requestModel(
    @Id val order_request_id: ObjectId,
    var farmer_id: ObjectId,
    var buyer_id: ObjectId,
    var product_id: ObjectId,
    var produce: cropModel,
)
