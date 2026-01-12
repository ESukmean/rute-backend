package it.intume.ruteapi.controller;

import it.intume.ruteapi.dto.GlobalResponse;
import it.intume.ruteapi.dto.poi.PoiResponse;
import it.intume.ruteapi.dto.poi.CreatePoiResponse;
import it.intume.ruteapi.dto.poi.CreatePoiRequest;
import it.intume.ruteapi.dto.route.RouteResponse;
import it.intume.ruteapi.dto.reel.ReelResponse;
import it.intume.ruteapi.service.PoiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pois")
public class PoiController {

    private final PoiService poiService;

    public PoiController(PoiService poiService) {
        this.poiService = poiService;
    }

    @GetMapping
    public GlobalResponse<PoiResponse> searchPois() {
        return GlobalResponse.success(poiService.searchPois());
    }

    @PostMapping
    public GlobalResponse<CreatePoiResponse> createPoi(@RequestBody CreatePoiRequest request) {
        return GlobalResponse.success(poiService.createPoi(request));
    }

    @GetMapping("/{poi_no}")
    public GlobalResponse<PoiResponse> getPoi(@PathVariable("poi_no") Long poiNo) {
        return GlobalResponse.success(poiService.getPoi(poiNo));
    }

    @GetMapping("/{poi_no}/routes")
    public GlobalResponse<RouteResponse> getRoutesByPoi(@PathVariable("poi_no") Long poiNo) {
        return GlobalResponse.success(poiService.getRoutesByPoi(poiNo));
    }

    @GetMapping("/{poi_no}/reels")
    public GlobalResponse<ReelResponse> getReelsByPoi(@PathVariable("poi_no") Long poiNo) {
        return GlobalResponse.success(poiService.getReelsByPoi(poiNo));
    }
}
