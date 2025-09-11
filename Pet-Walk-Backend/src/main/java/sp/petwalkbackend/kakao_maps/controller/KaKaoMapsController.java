package sp.petwalkbackend.kakao_maps.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import sp.petwalkbackend.kakao_maps.controller.request.MeetingPlaceRequest;
import sp.petwalkbackend.kakao_maps.controller.request.ReverseGeocodingRequest;
import sp.petwalkbackend.kakao_maps.controller.request.SearchRequest;
import sp.petwalkbackend.kakao_maps.controller.request.SearchType;
import sp.petwalkbackend.kakao_maps.controller.response.MeetingPlaceResponse;
import sp.petwalkbackend.kakao_maps.controller.response.ReverseGeocodingResponse;
import sp.petwalkbackend.kakao_maps.controller.response.SearchResponse;
import sp.petwalkbackend.kakao_maps.service.KakaoMapsService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/kakao-maps")
public class KaKaoMapsController {

    private final KakaoMapsService kakaoMapsService;

    @GetMapping("/search")
    public Mono<ResponseEntity<SearchResponse>> searchPlaces(
            @ModelAttribute SearchRequest query,
            @RequestParam SearchType searchType
    ) {
        return kakaoMapsService.searchPlaces(query, searchType)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    System.err.println("검색 에러: " + error.getMessage());
                    error.printStackTrace();
                    return Mono.just(ResponseEntity.internalServerError().build());
                });
    }

    @GetMapping("/reverse-geocoding")
    public Mono<ResponseEntity<ReverseGeocodingResponse>> reverseGeocoding(
            @ModelAttribute ReverseGeocodingRequest query) {

        return kakaoMapsService.reverseGeocoding(query)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    System.err.println("지오코딩 에러: " + error.getMessage());
                    error.printStackTrace();
                    return Mono.just(ResponseEntity.internalServerError().build());
                });
    }
    
    @PostMapping("/meeting-place")
    public Mono<ResponseEntity<MeetingPlaceResponse>> findMeetingPlace(
            @RequestBody MeetingPlaceRequest request) {
        
        return kakaoMapsService.findMeetingPlace(request)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    System.err.println("약속 장소 검색 에러: " + error.getMessage());
                    error.printStackTrace();
                    return Mono.just(ResponseEntity.badRequest().build());
                });
    }
}