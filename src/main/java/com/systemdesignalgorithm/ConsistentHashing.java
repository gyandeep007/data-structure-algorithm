package com.systemdesignalgorithm;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.SortedMap;
import java.util.TreeMap;

public class ConsistentHashing {

    private final int virtualNodes=100;
    SortedMap<Integer,String> ring = new TreeMap<>();

    public void addServer(String server){
        for (int i=0;i<virtualNodes;i++) {

            int  hash = hash(server+"#"+i);
            ring.put(hash,server);
        }

    }
    public void removeServer(String server) {
        for (int i = 0; i < virtualNodes; i++) {
            int hash = hash(server + "#" + i);
            ring.remove(hash);
        }
    }

    public String getServer(String key) {
        if (ring.isEmpty()) return null;

        int hash = hash(key);
        SortedMap<Integer, String> tailMap = ring.tailMap(hash);
        int nodeHash = tailMap.isEmpty() ? ring.firstKey() : tailMap.firstKey();
        return ring.get(nodeHash);
    }


    private int hash(String key)  {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(key.getBytes());
            byte[] digest = md.digest();
            return ((digest[0] & 0xFF << 24) |
                    (digest[0] & 0xFF << 24) |
                    (digest[0] & 0xFF << 24) |
                    (digest[0] & 0xFF << 24));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
