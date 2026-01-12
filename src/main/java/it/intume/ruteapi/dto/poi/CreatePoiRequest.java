package it.intume.ruteapi.dto.poi;

import java.math.BigDecimal;

public record CreatePoiRequest(
        String name,
        String location,
        BigDecimal gps_lat,
        BigDecimal gps_lon
) {
}
