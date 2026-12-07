package com.blueguard;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MarineApiResponse {

    private Double latitude;
    private Double longitude;

    private Current current;

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public Current getCurrent() {
        return current;
    }

    public static class Current {

        private String time;

        @JsonProperty("wave_height")
        private Double waveHeight;

        @JsonProperty("sea_surface_temperature")
        private Double seaSurfaceTemperature;

        @JsonProperty("ocean_current_velocity")
        private Double oceanCurrentVelocity;

        public String getTime() {
            return time;
        }

        public Double getWaveHeight() {
            return waveHeight;
        }

        public Double getSeaSurfaceTemperature() {
            return seaSurfaceTemperature;
        }

        public Double getOceanCurrentVelocity() {
            return oceanCurrentVelocity;
        }
    }
}