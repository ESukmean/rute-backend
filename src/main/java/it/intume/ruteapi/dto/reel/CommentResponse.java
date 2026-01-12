package it.intume.ruteapi.dto.reel;

import it.intume.ruteapi.dto.user.Author;
import java.time.OffsetDateTime;

public record CommentResponse(
        Long comment_no,
        String body,
        Author author,
        Integer like_count,
        Boolean my_liked,
        OffsetDateTime created_at
) {
}
