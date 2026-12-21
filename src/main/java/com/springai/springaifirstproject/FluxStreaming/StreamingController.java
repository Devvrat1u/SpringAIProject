package com.springai.springaifirstproject.FluxStreaming;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class StreamingController {

    private StreamingService streamingService;

    public StreamingController(StreamingService streamingService) {
        this.streamingService = streamingService;
    }

    @GetMapping("/streamChat")
    public ResponseEntity<Flux<String>> streamChat(@RequestParam("q") String query){
        return ResponseEntity.ok(this.streamingService.streamChat(query));
    }
}
