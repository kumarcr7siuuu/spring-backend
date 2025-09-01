package com.example.backend.model

import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "suggestion")
data class suggestionModel(
    @Id val sugg_id: ObjectId,
    var farmer_id: ObjectId,
    var suggestion: String
)
