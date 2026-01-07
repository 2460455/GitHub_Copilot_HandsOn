
package com.example.floyd;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FloydWarshallServiceTest {
    @Test
    void simpleGraph() {
        FloydWarshallService svc = new FloydWarshallService();
        double INF = Double.POSITIVE_INFINITY;
        double[][] m = {
            {0, 3, INF},
            {INF, 0, 1},
            {INF, INF, 0}
        };
        double[][] d = svc.compute(m);
        assertEquals(4.0, d[0][2], 1e-9);
    }
}
