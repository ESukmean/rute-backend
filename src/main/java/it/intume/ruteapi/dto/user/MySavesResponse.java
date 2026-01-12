package it.intume.ruteapi.dto.user;

import it.intume.ruteapi.dto.route.RouteResponse;
import java.util.List;

public record MySavesResponse(
        List<RouteResponse> routes
) {
}
