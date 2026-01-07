
package com.example.floyd;

import org.springframework.stereotype.Service;
import java.util.Arrays;

@Service
public class FloydWarshallService {
    public double[][] compute(double[][] matrix) {
        int n = matrix.length;
        double INF = Double.POSITIVE_INFINITY;
        double[][] dist = new double[n][n];
        for (int i = 0; i < n; i++) {
            dist[i] = Arrays.copyOf(matrix[i], n);
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }
        // Normalize negative zero
        for (int i=0;i<n;i++) for(int j=0;j<n;j++) if (dist[i][j] == -0.0) dist[i][j] = 0.0;
        return dist;
    }
}
