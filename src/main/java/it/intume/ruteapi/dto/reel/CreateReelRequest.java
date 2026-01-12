package it.intume.ruteapi.dto.reel;

import java.util.List;

public record CreateReelRequest(
        String title,
        String comment,
        Boolean is_public,
        String video_url,
        List<Long> tag_ids,
        List<Long> poi_ids,
        Long route_no
) {
}
