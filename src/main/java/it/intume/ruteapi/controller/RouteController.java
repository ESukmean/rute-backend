package it.intume.ruteapi.controller;

import it.intume.ruteapi.dto.GlobalResponse;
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
import it.intume.ruteapi.service.RouteService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/routes", "/rute"})
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @PostMapping
    public GlobalResponse<CreateRouteResponse> createRoute(@RequestBody CreateRouteRequest request) {
        return GlobalResponse.success(routeService.createRoute(request));
    }

    @GetMapping
    public GlobalResponse<RouteResponse> getRoutes() {
        return GlobalResponse.success(routeService.getRoutes());
    }

    @GetMapping("/{route_no}")
    public GlobalResponse<RouteResponse> getRoute(@PathVariable("route_no") Long routeNo) {
        return GlobalResponse.success(routeService.getRoute(routeNo));
    }

    @PatchMapping("/{route_no}")
    public GlobalResponse<UpdateResponse> updateRoute(@PathVariable("route_no") Long routeNo, @RequestBody UpdateRouteRequest request) {
        return GlobalResponse.success(routeService.updateRoute(routeNo, request));
    }

    @DeleteMapping("/{route_no}")
    public GlobalResponse<DeleteResponse> deleteRoute(@PathVariable("route_no") Long routeNo) {
        return GlobalResponse.success(routeService.deleteRoute(routeNo));
    }

    @PostMapping("/{route_no}/publish")
    public GlobalResponse<PublishResponse> publishRoute(@PathVariable("route_no") Long routeNo) {
        return GlobalResponse.success(routeService.publishRoute(routeNo));
    }

    @DeleteMapping("/{route_no}/publish")
    public GlobalResponse<PublishResponse> unpublishRoute(@PathVariable("route_no") Long routeNo) {
        return GlobalResponse.success(routeService.unpublishRoute(routeNo));
    }

    @PutMapping("/{route_no}/thumbnail")
    public GlobalResponse<ThumbnailResponse> uploadThumbnail(@PathVariable("route_no") Long routeNo) {
        return GlobalResponse.success(routeService.uploadThumbnail(routeNo));
    }

    @PostMapping("/{route_no}/like")
    public GlobalResponse<LikeResponse> likeRoute(@PathVariable("route_no") Long routeNo) {
        return GlobalResponse.success(routeService.likeRoute(routeNo));
    }

    @DeleteMapping("/{route_no}/like")
    public GlobalResponse<LikeResponse> unlikeRoute(@PathVariable("route_no") Long routeNo) {
        return GlobalResponse.success(routeService.unlikeRoute(routeNo));
    }

    @PostMapping("/{route_no}/save")
    public GlobalResponse<SaveResponse> saveRoute(@PathVariable("route_no") Long routeNo) {
        return GlobalResponse.success(routeService.saveRoute(routeNo));
    }

    @DeleteMapping("/{route_no}/save")
    public GlobalResponse<SaveResponse> unsaveRoute(@PathVariable("route_no") Long routeNo) {
        return GlobalResponse.success(routeService.unsaveRoute(routeNo));
    }

    @GetMapping("/{route_no}/members")
    public GlobalResponse<MembersResponse> getMembers(@PathVariable("route_no") Long routeNo) {
        return GlobalResponse.success(routeService.getMembers(routeNo));
    }

    @PostMapping("/{route_no}/members")
    public GlobalResponse<AddMemberResponse> addMember(@PathVariable("route_no") Long routeNo, @RequestBody AddMemberRequest request) {
        return GlobalResponse.success(routeService.addMember(routeNo, request));
    }

    @PatchMapping("/{route_no}/members/{user_no}")
    public GlobalResponse<UpdateMemberResponse> updateMember(@PathVariable("route_no") Long routeNo, @PathVariable("user_no") Long userNo, @RequestBody UpdateMemberRequest request) {
        return GlobalResponse.success(routeService.updateMember(routeNo, userNo, request));
    }

    @DeleteMapping("/{route_no}/members/{user_no}")
    public GlobalResponse<RemoveMemberResponse> removeMember(@PathVariable("route_no") Long routeNo, @PathVariable("user_no") Long userNo) {
        return GlobalResponse.success(routeService.removeMember(routeNo, userNo));
    }
}
