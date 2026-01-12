package it.intume.ruteapi.service;

import it.intume.ruteapi.db.repository.*;
import it.intume.ruteapi.dto.route.CreateRouteResponse;
import it.intume.ruteapi.dto.route.CreateRouteRequest;
import it.intume.ruteapi.dto.route.RouteResponse;
import it.intume.ruteapi.dto.common.UpdateResponse;
import it.intume.ruteapi.dto.route.UpdateRouteRequest;
import it.intume.ruteapi.dto.common.DeleteResponse;
import it.intume.ruteapi.dto.common.PublishResponse;
import it.intume.ruteapi.dto.common.ThumbnailResponse;
import it.intume.ruteapi.dto.common.LikeResponse;
import it.intume.ruteapi.dto.common.SaveResponse;
import it.intume.ruteapi.dto.route.MembersResponse;
import it.intume.ruteapi.dto.route.AddMemberResponse;
import it.intume.ruteapi.dto.route.AddMemberRequest;
import it.intume.ruteapi.dto.route.UpdateMemberResponse;
import it.intume.ruteapi.dto.route.UpdateMemberRequest;
import it.intume.ruteapi.dto.route.RemoveMemberResponse;
import org.springframework.stereotype.Service;

@Service
public class RouteService {

    private final RouteRepository routeRepository;
    private final RouteLikeRepository routeLikeRepository;
    private final RouteSaveRepository routeSaveRepository;
    private final RouteMemberRepository routeMemberRepository;
    private final RouteTagRepository routeTagRepository;
    private final PoiRefRepository poiRefRepository;

    public RouteService(RouteRepository routeRepository, RouteLikeRepository routeLikeRepository, RouteSaveRepository routeSaveRepository, RouteMemberRepository routeMemberRepository, RouteTagRepository routeTagRepository, PoiRefRepository poiRefRepository) {
        this.routeRepository = routeRepository;
        this.routeLikeRepository = routeLikeRepository;
        this.routeSaveRepository = routeSaveRepository;
        this.routeMemberRepository = routeMemberRepository;
        this.routeTagRepository = routeTagRepository;
        this.poiRefRepository = poiRefRepository;
    }

    public CreateRouteResponse createRoute(CreateRouteRequest request) {
        return null;
    }

    public RouteResponse getRoutes() {
        return null;
    }

    public RouteResponse getRoute(Long routeNo) {
        return null;
    }

    public UpdateResponse updateRoute(Long routeNo, UpdateRouteRequest request) {
        return null;
    }

    public DeleteResponse deleteRoute(Long routeNo) {
        return null;
    }

    public PublishResponse publishRoute(Long routeNo) {
        return null;
    }

    public PublishResponse unpublishRoute(Long routeNo) {
        return null;
    }

    public ThumbnailResponse uploadThumbnail(Long routeNo) {
        return null;
    }

    public LikeResponse likeRoute(Long routeNo) {
        return null;
    }

    public LikeResponse unlikeRoute(Long routeNo) {
        return null;
    }

    public SaveResponse saveRoute(Long routeNo) {
        return null;
    }

    public SaveResponse unsaveRoute(Long routeNo) {
        return null;
    }

    public MembersResponse getMembers(Long routeNo) {
        return null;
    }

    public AddMemberResponse addMember(Long routeNo, AddMemberRequest request) {
        return null;
    }

    public UpdateMemberResponse updateMember(Long routeNo, Long userNo, UpdateMemberRequest request) {
        return null;
    }

    public RemoveMemberResponse removeMember(Long routeNo, Long userNo) {
        return null;
    }
}
