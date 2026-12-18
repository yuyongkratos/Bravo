package com.bravo.algorithm.binarysearch;

/**
 * 二分查找。
 * <p>
 * 前提：数组有序（升序），时间复杂度 O(log n)，空间复杂度 O(1)。
 */
public class BinarySearch {

    /**
     * 在升序数组中查找 target，返回其下标；不存在返回 -1。
     */
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
