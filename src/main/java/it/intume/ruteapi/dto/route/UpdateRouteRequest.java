package it.intume.ruteapi.dto.route;

import java.util.List;
import java.util.Map;

public record UpdateRouteRequest(
        String title,
        String comment,
        Map<String, Object> routes_json,
        List<Long> tag_ids,
        List<Long> poi_ids
) {
}
