package it.intume.ruteapi.dto.reel;

import java.util.List;

public record UpdateReelRequest(
        String title,
        String comment,
        Boolean is_public,
        List<Long> tag_ids,
        List<Long> poi_ids
) {
}
