
package com.example.dijkstra;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/dijkstra")
public class DijkstraController {
    private final DijkstraService service;
    public DijkstraController(DijkstraService service) { this.service = service; }

    @PostMapping("/compute")
    public Map<String, Double> compute(@RequestBody GraphRequest req) {
        return service.compute(req);
    }
}

record GraphRequest(java.util.List<String> nodes, java.util.List<EdgeRequest> edges, String source) {}
record EdgeRequest(String from, String to, double weight) {}
