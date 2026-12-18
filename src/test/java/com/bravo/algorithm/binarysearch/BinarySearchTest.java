package com.bravo.algorithm.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BinarySearchTest {

    @Test
    void found() {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        assertEquals(4, BinarySearch.search(nums, 9));
        assertEquals(0, BinarySearch.search(nums, -1));
        assertEquals(5, BinarySearch.search(nums, 12));
    }

    @Test
    void notFound() {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        assertEquals(-1, BinarySearch.search(nums, 2));
        assertEquals(-1, BinarySearch.search(new int[]{}, 1));
    }
}
