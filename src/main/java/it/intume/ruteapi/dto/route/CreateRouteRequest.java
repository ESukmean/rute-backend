package it.intume.ruteapi.dto.route;

import java.util.List;
import java.util.Map;

public record CreateRouteRequest(
        String title,
        String comment,
        Boolean is_public,
        Map<String, Object> routes_json,
        List<Long> tag_ids,
        List<Long> poi_ids,
        List<Member> members
) {
}
