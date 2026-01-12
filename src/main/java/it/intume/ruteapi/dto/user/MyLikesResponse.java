package it.intume.ruteapi.dto.user;

import it.intume.ruteapi.dto.reel.ReelResponse;
import it.intume.ruteapi.dto.route.RouteResponse;
import java.util.List;

public record MyLikesResponse(
        List<ReelResponse> reels,
        List<RouteResponse> routes
) {
}
