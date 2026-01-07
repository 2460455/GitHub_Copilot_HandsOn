
package com.example.binary;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/binary")
public class BinarySearchController {
    private final BinarySearchService service;
    public BinarySearchController(BinarySearchService service) { this.service = service; }

    @PostMapping("/search")
    public Result search(@RequestBody Request req) {
        int idx = service.search(req.array(), req.target());
        return new Result(idx);
    }

    record Request(int[] array, int target) {}
    record Result(int index) {}
}
