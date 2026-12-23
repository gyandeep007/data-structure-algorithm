package com.gyan.problemsolving.maths;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void gcd() {
        System.out.println(Problem.gcd(6,8));
    }

    @Test
    void primeFactors() {
        System.out.println(Problem.primeFactors(36));
    }

    @Test
    void primeFactorsV1() {
        System.out.println(Problem.primeFactors(450));
    }

    @Test
    void primeFactorsV2() {
        System.out.println(Problem.primeFactors(6745673));
    }
}