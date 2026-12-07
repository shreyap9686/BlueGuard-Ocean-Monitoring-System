package com.blueguard;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class MarineApiService {

    private final RestClient restClient = RestClient.create();

    private final CoastalLocationRepository locationRepository;

    public MarineApiService(CoastalLocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public MarineApiResponse getMarineDataByLocation(Long locationId) {

        // Get location from MySQL
        CoastalLocation location = locationRepository.findById(locationId)
                .orElseThrow(() -> new RuntimeException("Location not found"));

        // Get coordinates
        Double latitude = location.getLatitude();
        Double longitude = location.getLongitude();

        // Build Open-Meteo API URL
        String url = "https://marine-api.open-meteo.com/v1/marine"
                + "?latitude=" + latitude
                + "&longitude=" + longitude
                + "&current=wave_height,sea_surface_temperature,ocean_current_velocity"
                + "&timezone=Asia/Kolkata";

        // Fetch marine data
        return restClient.get()
                .uri(url)
                .retrieve()
                .body(MarineApiResponse.class);
    }
}
