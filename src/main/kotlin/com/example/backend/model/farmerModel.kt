package com.example.backend.model

import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "farmer")
data class farmerModel(
    @Id val id: ObjectId? = null,
    var name: String? = null,
    var phone: String,
    var address: String? = null,
    var adharNo: String? = null,
)
