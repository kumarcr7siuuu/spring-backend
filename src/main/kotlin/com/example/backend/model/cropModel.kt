package com.example.backend.model

import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "crop")
data class cropModel(
    @Id val crop_id: ObjectId? = null,
    var name: String? = null,
    var farmerid: ObjectId? = null,
    var quantity : String? = null,
    var quality: String?=null
)
