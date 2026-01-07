
package com.example.binary;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BinarySearchServiceTest {
    @Test
    void found() {
        BinarySearchService svc = new BinarySearchService();
        int idx = svc.search(new int[]{1,3,5,7,9}, 7);
        assertEquals(3, idx);
    }
    @Test
    void notFound() {
        BinarySearchService svc = new BinarySearchService();
        int idx = svc.search(new int[]{1,3,5}, 2);
        assertEquals(-1, idx);
    }
}
