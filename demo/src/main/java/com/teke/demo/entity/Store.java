package com.teke.demo.entity;

import lombok.Data;

import java.util.*;

@Data
public class Store {
    String name;
    Double lat;
    Double lng;
    Map<String, Date> courierEntryTimes = new HashMap<>();
}
