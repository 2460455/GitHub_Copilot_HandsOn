
package com.example.toposort;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TopologicalSortService {
    public Result sort(List<String> nodes, List<Edge> edges) {
        Map<String, Integer> indeg = new HashMap<>();
        Map<String, List<String>> adj = new HashMap<>();
        for (String n : nodes) { indeg.put(n, 0); adj.put(n, new ArrayList<>()); }
        for (Edge e : edges) {
            adj.get(e.from()).add(e.to());
            indeg.put(e.to(), indeg.getOrDefault(e.to(), 0) + 1);
        }
        Deque<String> q = new ArrayDeque<>();
        for (String n : nodes) if (indeg.get(n) == 0) q.add(n);
        List<String> order = new ArrayList<>();
        int visited = 0;
        while (!q.isEmpty()) {
            String u = q.remove();
            order.add(u);
            visited++;
            for (String v : adj.getOrDefault(u, Collections.emptyList())) {
                indeg.put(v, indeg.get(v) - 1);
                if (indeg.get(v) == 0) q.add(v);
            }
        }
        boolean hasCycle = visited != nodes.size();
        return new Result(order, hasCycle);
    }
    public static record Edge(String from, String to) {}
    public static record Result(java.util.List<String> order, boolean hasCycle) {}
}
