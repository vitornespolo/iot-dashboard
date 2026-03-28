package com.example.iot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SensorDataDTO {

    @NotBlank
    private String deviceId;
    @NotNull
    private Double temperature;
    @NotNull
    private Double humidity;
    @NotNull
    private long timestamp;
}
