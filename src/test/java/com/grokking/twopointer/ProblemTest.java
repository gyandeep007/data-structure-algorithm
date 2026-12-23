package com.grokking.twopointer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void reverseWords() {
        System.out.println(Problem.reverseWords("The quick brown fox jumped over a lazy dog"));
    }

    @Test
    void validWordAbbreviation() {
        System.out.println(Problem.validWordAbbreviation("y","z"));
    }

    @Test
    void isStrobogrammatic() {
        System.out.println(Problem.isStrobogrammatic("818"));
    }

    @Test
    void minMovesToMakePalindrome() {
        System.out.println(Problem.minMovesToMakePalindrome("arcacer"));
    }

    @Test
    void validWordAbbreviationV1T1() {
        System.out.println(Problem.validWordAbbreviationV1("internationalization","13iz4n"));
    }
    @Test
    void validWordAbbreviationV1T2() {
        System.out.println(Problem.validWordAbbreviationV1("kkusiyrkmr","10"));
    }

}
