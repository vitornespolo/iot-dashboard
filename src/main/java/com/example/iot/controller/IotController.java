package com.example.iot.controller;

import com.example.iot.domain.SensorData;
import com.example.iot.dto.SensorDataDTO;
import com.example.iot.repository.SensorRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/iot")
public class IotController {

    @Autowired
    private SensorRepository sensorRepository;

    @PostMapping("/dados")
    public ResponseEntity<?> salvar(@Valid @RequestBody SensorDataDTO dto){

        SensorData data = new SensorData();

        data.setDeviceId(dto.getDeviceId());
        data.setTemperature(dto.getTemperature());
        data.setHumidity(dto.getHumidity());
        data.setTimestamp(dto.getTimestamp());
        data.setDataHora(LocalDateTime.now());

        sensorRepository.save(data);
        System.out.println("Salvo Com Sucesso: " + data.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(data);
    }

    @GetMapping("/dados/grafico")
    public List<SensorData> grafico() {
        return sensorRepository.findTop20ByOrderByDataHoraDesc();
    }

    @GetMapping("/ultimos")
    public List<SensorData> ultimos() {
        return sensorRepository.findTop10ByOrderByDataHoraDesc();
    }

    @GetMapping("/media-temperatura")
    public Double mediaTemperatura() {
        return sensorRepository.mediaTemperatura();
    }
}
