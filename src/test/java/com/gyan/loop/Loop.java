package com.gyan.loop;

import org.junit.jupiter.api.Test;

public class Loop {

    @Test
    void forLoop(){
        for (int i = 1; i <=5 ; i++) {
            System.out.println(i);
        }
    }

    @Test
    void whileLoop(){
        int i=1;
        while (i <=5 ) {
            System.out.println(i);
            i++;
        }
    }
}
