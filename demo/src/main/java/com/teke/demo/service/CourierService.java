package com.teke.demo.service;

import com.teke.demo.dto.CourierDTO;
import com.teke.demo.entity.Courier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CourierService {

    @Autowired
    private StoreService storeService;

    List<Courier> couriers = new ArrayList<>();

    private Map<String, Courier> courierMap = new HashMap<>();
    private List<ICourier> couriersForupdate = new ArrayList<>();

    public void addCourier(CourierDTO courier) {

        if (courierMap.containsKey(courier.getName())) {
            notifyObservers(courier);

            //courierMap'de olan kuryeyi bulup total mesafesini güncllycez. Sonra da burada store'da olan kurye bilgisini update edicez?
            Courier existingCourier = courierMap.get(courier.getName());
            Double distance = getTotalDistance(courier,existingCourier);
            existingCourier.setTotalDistance(existingCourier.getTotalDistance() + distance);
            existingCourier.setEnteredAt(courier.getEnteredAt() != null ? courier.getEnteredAt() : existingCourier.getEnteredAt());
            existingCourier.setLat(courier.getLat() != null ? courier.getLat() : existingCourier.getLat());
            existingCourier.setLng(courier.getLng() != null ? courier.getLng() : existingCourier.getLng());
            courierMap.put(existingCourier.getName(), existingCourier);
            System.out.println("Courier" +existingCourier.getName() + " total Distance: " + existingCourier.getTotalDistance() + " meters");
            return;
        }
        Courier courierEntity = new Courier();
        courierEntity.setName(courier.getName());
        courierEntity.setLat(courier.getLat());
        courierEntity.setLng(courier.getLng());
        courierEntity.setTotalDistance(0.0);

        courierMap.put(courier.getName(), courierEntity);
        System.out.println("Courier added successfully.");
        notifyObservers(courier);

    }
    public void registerObserver(ICourier iCourier) {
        couriersForupdate.add(iCourier);
    }


    private void notifyObservers(CourierDTO courier) {
        for (ICourier courier1 : couriersForupdate) {
            courier1.update(courier);
        }
    }

    public double getTotalDistance(CourierDTO courierNow, Courier courierlast) {
        double lat = courierNow.getLat() - courierlast.getLat();
        double lng = courierNow.getLng() - courierlast.getLng();
        double distance = Math.sqrt(lat * lat + lng * lng);
        return distance;
    }

}
