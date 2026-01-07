
package com.example.toposort;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/toposort")
public class TopologicalSortController {
    private final TopologicalSortService service;
    public TopologicalSortController(TopologicalSortService service) { this.service = service; }

    @PostMapping("/sort")
    public TopologicalSortService.Result sort(@RequestBody Req req) {
        List<TopologicalSortService.Edge> edges = new java.util.ArrayList<>();
        for (String[] e : req.edges()) edges.add(new TopologicalSortService.Edge(e[0], e[1]));
        return service.sort(req.nodes(), edges);
    }

    record Req(java.util.List<String> nodes, java.util.List<String[]> edges) {}
}
