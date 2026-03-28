package com.example.iot.repository;

import com.example.iot.domain.SensorData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SensorRepository extends JpaRepository<SensorData, Long> {

    List<SensorData> findTop20ByOrderByDataHoraDesc();

    List<SensorData> findTop10ByOrderByDataHoraDesc();

    @Query("SELECT AVG(d.temperature) FROM SensorData d")
    Double mediaTemperatura();
}
