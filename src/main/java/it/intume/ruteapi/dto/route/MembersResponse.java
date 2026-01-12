package it.intume.ruteapi.dto.route;

import java.util.List;

public record MembersResponse(
        List<MemberResponse> items
) {
}
