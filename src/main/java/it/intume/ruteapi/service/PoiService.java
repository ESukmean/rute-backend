package it.intume.ruteapi.service;

import it.intume.ruteapi.db.repository.PoiRepository;
import it.intume.ruteapi.db.repository.PoiRefRepository;
import it.intume.ruteapi.dto.poi.PoiResponse;
import it.intume.ruteapi.dto.poi.CreatePoiResponse;
import it.intume.ruteapi.dto.poi.CreatePoiRequest;
import it.intume.ruteapi.dto.route.RouteResponse;
import it.intume.ruteapi.dto.reel.ReelResponse;
import org.springframework.stereotype.Service;

@Service
public class PoiService {

    private final PoiRepository poiRepository;
    private final PoiRefRepository poiRefRepository;

    public PoiService(PoiRepository poiRepository, PoiRefRepository poiRefRepository) {
        this.poiRepository = poiRepository;
        this.poiRefRepository = poiRefRepository;
    }

    public PoiResponse searchPois() {
        return null;
    }

    public CreatePoiResponse createPoi(CreatePoiRequest request) {
        return null;
    }

    public PoiResponse getPoi(Long poiNo) {
        return null;
    }

    public RouteResponse getRoutesByPoi(Long poiNo) {
        return null;
    }

    public ReelResponse getReelsByPoi(Long poiNo) {
        return null;
    }
}
