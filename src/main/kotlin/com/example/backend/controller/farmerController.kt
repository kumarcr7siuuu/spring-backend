package com.example.backend.controller

import com.example.backend.services.farmerService
import com.example.backend.model.farmerModel
import com.example.backend.services.farmerRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.support.SessionStatus

data class farmerResponse(
    var name: String? = null,
    var phone: String? = null,
    var address: String? = null,
    var adharNo: String? = null,
)

fun farmerModel.toFarmerResponse(): farmerResponse{
return farmerResponse(
    name = this.name,
    phone = this.phone,
    address = this.address,
    adharNo = this.adharNo,
)
}


@RestController
@RequestMapping("/farmer")
class farmerController(

    private val farmerService: farmerService
) {
    @PostMapping
    fun addFarmer(@RequestBody farmerRequest: farmerRequest, sessionStatus: SessionStatus): ResponseEntity<farmerResponse>{
        val createdFarmer = farmerService.createfarmer(farmerRequest)
        val response= createdFarmer.toFarmerResponse()
        return ResponseEntity( response, HttpStatus.CREATED)
    }

}