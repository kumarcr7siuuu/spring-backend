package com.example.backend.services

import com.example.backend.model.farmerModel
import com.example.backend.repository.cropRepo
import com.example.backend.repository.farmerRepo
import com.example.backend.repository.orderRepo
import com.example.backend.repository.suggestionRepo
import org.bson.types.ObjectId
import org.springframework.stereotype.Service

//fun farmerModel.toFarmerRespnse():farmerResponse{
//
//}

data class farmerRequest(
    val name: String? = null,
    val phone: String,
    val address: String? = null,
    val adharNo: String? = null,
)

// for testing
data class farmerResponse(
    var name: String? = null,
    var phone: String? = null,
    var address: String? = null,
    var adharNo: String? = null,
)

@Service
class farmerService(
    private val farmerRepo: farmerRepo,
    private val cropRepo: cropRepo,
//    private val suggestionRepo: suggestionRepo,
//    private val orderRepo: orderRepo
){
    fun createfarmer(body:farmerRequest):farmerModel=

        farmerRepo.save(
            farmerModel(
                name = body.name,
                phone = body.phone,
                address = body.address,
                adharNo = body.adharNo
            )
        )

//    fun getfarmer(id: ObjectId) = farmerRepo.findById(id)

}