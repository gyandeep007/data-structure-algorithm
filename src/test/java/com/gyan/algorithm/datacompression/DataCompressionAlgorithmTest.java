package com.gyan.algorithm.datacompression;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DataCompressionAlgorithmTest {

    @Test
    void runLengthEncoding() {
        String text = "aaaaaaabbbbcc";
        String encoded = DataCompressionAlgorithm.runLengthEncoding(text);
        System.out.println(encoded);
    }

    @Test
    void runLengthDecoding() {
        String decode = "7a4b2c";
        String decoded = DataCompressionAlgorithm.runLengthDecoding(decode);
        System.out.println(decoded);
    }
}
