package com.blueguard;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/marine")
public class MarineApiController {

    private final MarineApiService marineApiService;

    public MarineApiController(MarineApiService marineApiService) {
        this.marineApiService = marineApiService;
    }

    @GetMapping("/{locationId}")
    public MarineApiResponse getMarineData(@PathVariable Long locationId) {
        return marineApiService.getMarineDataByLocation(locationId);
    }
}
