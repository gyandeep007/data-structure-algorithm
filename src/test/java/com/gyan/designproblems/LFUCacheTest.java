package com.gyan.designproblems;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LFUCacheTest {

    @Test
    void testBasicGetPutOperation(){
        LFUCache cache = new LFUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        System.out.println(cache.get(1)); // Expected: 10 (Frequency of key 1 becomes 2)
        cache.put(3, 30); // Evicts key 2 (LFU policy)
        System.out.println(cache.get(2)); // Expected: -1 (key 2 was removed)
        System.out.println(cache.get(3)); // Expected: 30
    }

    @Test
    void testLeetCode(){
        LFUCache lfu = new LFUCache(2);
        lfu.put(1,1);
        lfu.put(2,2);
        System.out.println(lfu.get(1));
        lfu.put(3,3);
        System.out.println(lfu.get(2));
        System.out.println(lfu.get(3));
        lfu.put(4,4);
    }

}
