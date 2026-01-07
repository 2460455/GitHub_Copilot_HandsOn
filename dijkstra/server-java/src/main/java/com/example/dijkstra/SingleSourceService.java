
package com.example.dijkstra;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DijkstraService {
    public Map<String, Double> compute(GraphRequest graph) {
        Map<String, List<Edge>> adj = new HashMap<>();
        for (String node : graph.nodes()) adj.put(node, new ArrayList<>());
        for (EdgeRequest e : graph.edges()) {
            adj.computeIfAbsent(e.from(), k -> new ArrayList<>()).add(new Edge(e.to(), e.weight()));
        }
        Map<String, Double> dist = new HashMap<>();
        for (String node : graph.nodes()) dist.put(node, Double.POSITIVE_INFINITY);
        dist.put(graph.source(), 0.0);
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingDouble(n -> n.dist));
        pq.add(new Node(graph.source(), 0.0));
        while (!pq.isEmpty()) {
            Node cur = pq.poll();
            if (cur.dist > dist.get(cur.id)) continue;
            for (Edge e : adj.getOrDefault(cur.id, Collections.emptyList())) {
                double nd = cur.dist + e.weight;
                if (nd < dist.get(e.to)) {
                    dist.put(e.to, nd);
                    pq.add(new Node(e.to, nd));
                }
            }
        }
        return dist;
    }
    static class Node { String id; double dist; Node(String i,double d){id=i;dist=d;} }
    static class Edge { String to; double weight; Edge(String t,double w){to=t;weight=w;} }
}
