
package com.example.dijkstra;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class DijkstraServiceTest {
    @Test
    void simpleGraph() {
        DijkstraService svc = new DijkstraService();
        List<String> nodes = Arrays.asList("A","B","C");
        List<EdgeRequest> edges = Arrays.asList(
            new EdgeRequest("A","B", 2.0),
            new EdgeRequest("B","C", 3.0),
            new EdgeRequest("A","C", 10.0)
        );
        GraphRequest gr = new GraphRequest(nodes, edges, "A");
        Map<String, Double> dist = svc.compute(gr);
        assertEquals(5.0, dist.get("C"), 1e-9);
    }
}
