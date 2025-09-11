package sp.petwalkbackend.kakao_maps.service;


import reactor.core.publisher.Mono;
import sp.petwalkbackend.kakao_maps.controller.request.MeetingPlaceRequest;
import sp.petwalkbackend.kakao_maps.controller.request.ReverseGeocodingRequest;
import sp.petwalkbackend.kakao_maps.controller.request.SearchRequest;
import sp.petwalkbackend.kakao_maps.controller.request.SearchType;
import sp.petwalkbackend.kakao_maps.controller.response.MeetingCenterPoint;
import sp.petwalkbackend.kakao_maps.controller.response.MeetingPlaceResponse;
import sp.petwalkbackend.kakao_maps.controller.response.ReverseGeocodingResponse;
import sp.petwalkbackend.kakao_maps.controller.response.SearchResponse;

import java.util.List;
import java.util.Map;

public interface KakaoMapsService {
    Mono<SearchResponse> searchPlaces(SearchRequest query, SearchType searchType);

    Mono<ReverseGeocodingResponse> reverseGeocoding(ReverseGeocodingRequest query);

    Mono<MeetingCenterPoint> calculateCenterPoint(List<Map<String, Double>> locations)
            ;
    Mono<MeetingPlaceResponse> findMeetingPlace(MeetingPlaceRequest request);
}
