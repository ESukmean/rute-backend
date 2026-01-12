package it.intume.ruteapi.dto.reel;

import it.intume.ruteapi.dto.user.Author;
import it.intume.ruteapi.dto.tag.TagResponse;
import it.intume.ruteapi.dto.poi.PoiResponse;
import java.time.OffsetDateTime;
import java.util.List;

public record ReelResponse(
        Long reel_no,
        String title,
        String comment,
        Boolean is_public,
        String video_url,
        Author author,
        Integer like_count,
        Integer comment_count,
        Boolean my_liked,
        List<TagResponse> tags,
        List<PoiResponse> pois,
        OffsetDateTime created_at
) {
}
