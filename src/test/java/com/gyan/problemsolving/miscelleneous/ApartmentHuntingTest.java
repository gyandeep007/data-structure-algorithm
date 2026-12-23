package com.gyan.problemsolving.miscelleneous;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ApartmentHuntingTest {

    @Test
    void solve1() {
        Map<String,Boolean> map1 = new HashMap<>();
        map1.put("gym" , false);
        map1.put("school" , true);
        map1.put("store" , false);
        Map<String,Boolean> map2 = new HashMap<>();
        map2.put("gym" , true);
        map2.put("school" , false);
        map2.put("store" , false);
        Map<String,Boolean> map3 = new HashMap<>();
        map3.put("gym" , true);
        map3.put("school" , true);
        map3.put("store" , false);
        Map<String,Boolean> map4 = new HashMap<>();
        map4.put("gym" , false);
        map4.put("school" , true);
        map4.put("store" , false);
        Map<String,Boolean> map5 = new HashMap<>();
        map5.put("gym" , false);
        map5.put("school" , true);
        map5.put("store" , true);
        Map<String,Boolean>[] blocks = new Map[5];
        blocks[0] = map1;
        blocks[1] = map2;
        blocks[2] = map3;
        blocks[3] = map4;
        blocks[4] = map5;
        String[] req = new String[3];
        req[0] = "gym";
        req[1] = "school";
        req[2] = "store";




        int i = ApartmentHunting.solve1(blocks, req);
        System.out.println(i);
    }

    @Test
    void fillDistance() {
        Map<String,Boolean> map1 = new HashMap<>();
        map1.put("gym" , false);
        map1.put("school" , true);
        map1.put("store" , false);
        Map<String,Boolean> map2 = new HashMap<>();
        map2.put("gym" , true);
        map2.put("school" , false);
        map2.put("store" , false);
        Map<String,Boolean> map3 = new HashMap<>();
        map3.put("gym" , true);
        map3.put("school" , true);
        map3.put("store" , false);
        Map<String,Boolean> map4 = new HashMap<>();
        map4.put("gym" , false);
        map4.put("school" , true);
        map4.put("store" , false);
        Map<String,Boolean> map5 = new HashMap<>();
        map5.put("gym" , false);
        map5.put("school" , true);
        map5.put("store" , true);
        Map<String,Boolean>[] blocks = new Map[5];
        blocks[0] = map1;
        blocks[1] = map2;
        blocks[2] = map3;
        blocks[3] = map4;
        blocks[4] = map5;
        String req = "gym";
        int[] ans = ApartmentHunting.fillDistance(blocks,req);
        Utility.printArray(ans);
    }
}
