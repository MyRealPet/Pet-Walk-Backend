package sp.petwalkbackend.kakao_maps.service;


import reactor.core.publisher.Mono;
import sp.petwalkbackend.kakao_maps.controller.request.ReverseGeocodingRequest;
import sp.petwalkbackend.kakao_maps.controller.request.SearchRequest;
import sp.petwalkbackend.kakao_maps.controller.request.SearchType;
import sp.petwalkbackend.kakao_maps.controller.response.ReverseGeocodingResponse;
import sp.petwalkbackend.kakao_maps.controller.response.SearchResponse;


public interface KakaoMapsService {
    Mono<SearchResponse> searchPlaces(SearchRequest query, SearchType searchType);

    Mono<ReverseGeocodingResponse> reverseGeocoding(ReverseGeocodingRequest query);
}
