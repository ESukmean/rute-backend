package it.intume.ruteapi.dto.route;

import it.intume.ruteapi.dto.user.Author;
import it.intume.ruteapi.dto.route.MemberResponse;
import it.intume.ruteapi.dto.tag.TagResponse;
import it.intume.ruteapi.dto.poi.PoiResponse;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

public record RouteResponse(
        Long route_no,
        String title,
        String comment,
        Boolean is_public,
        String thumbnail_url,
        Map<String, Object> routes_json,
        Author author,
        List<MemberResponse> members,
        List<TagResponse> tags,
        List<PoiResponse> pois,
        OffsetDateTime created_at
) {
}
