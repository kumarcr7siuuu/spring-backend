package com.example.backend.services

import com.example.backend.model.cropModel
import com.example.backend.repository.cropRepo
import com.example.backend.repository.farmerRepo
import org.bson.types.ObjectId
import org.springframework.stereotype.Service

data class cropRequest(
    var name: String? = null,
    var farmerId: ObjectId,
    var quantity : String? = null,
    var quality: String?=null
)
@Service
class cropService(
    private val farmerRepo: farmerRepo,
    private val cropRepo: cropRepo
) {
    fun create_crop(request: cropRequest): cropModel{
        val farmer = farmerRepo.findById(request.farmerId)
            .orElseThrow { IllegalStateException("Farmer not found with ID: ${request.farmerId}") }

    return cropRepo.save(
            cropModel(
                name = request.name,
                farmerid = request.farmerId,
                quantity = request.quantity,
                quality = request.quality
            )
        )
    }

//    fun

    fun findAllCropByFarmerId(farmerid: ObjectId): List<cropModel> = cropRepo.findAllByFarmerid(farmerid)

    fun findAll() = cropRepo.findAll()
}