package com.teke.demo.dto;

import com.teke.demo.entity.Courier;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourierDTO  {
    Date enteredAt;
    String name;
    Double lat;
    Double lng;
}
