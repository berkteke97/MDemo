package com.teke.demo.controller;

import com.teke.demo.dto.CourierDTO;
import com.teke.demo.entity.Courier;
import com.teke.demo.service.CourierService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/controller")
@RequiredArgsConstructor
public class CourierController {

     @Autowired
     CourierService courierService;

     @PostMapping("/couriers")
     public CourierDTO addCourier(@RequestBody CourierDTO courierDTO) {
          courierService.addCourier(courierDTO);
          return courierDTO;
     }
}
