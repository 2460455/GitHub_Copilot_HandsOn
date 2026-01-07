
package com.example.toposort;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class TopologicalSortServiceTest {
    @Test
    void simpleDag() {
        TopologicalSortService svc = new TopologicalSortService();
        List<String> nodes = Arrays.asList("A","B","C");
        List<TopologicalSortService.Edge> edges = Arrays.asList(new TopologicalSortService.Edge("A","B"), new TopologicalSortService.Edge("B","C"));
        TopologicalSortService.Result r = svc.sort(nodes, edges);
        assertFalse(r.hasCycle());
        assertEquals(Arrays.asList("A","B","C"), r.order());
    }
}
