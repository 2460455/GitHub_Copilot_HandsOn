
package com.example.floyd;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/floyd")
public class FloydWarshallController {
    private final FloydWarshallService service;
    public FloydWarshallController(FloydWarshallService service) { this.service = service; }

    @PostMapping("/compute")
    public Result compute(@RequestBody MatrixRequest req) {
        double[][] dist = service.compute(req.matrix());
        return new Result(dist);
    }

    record MatrixRequest(double[][] matrix) {}
    record Result(double[][] distances) {}
}
