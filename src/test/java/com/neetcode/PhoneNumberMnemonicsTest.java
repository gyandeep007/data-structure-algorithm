package com.neetcode;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PhoneNumberMnemonicsTest {

    @Test
    void solve() {
        List<String> output = new ArrayList<>();
        PhoneNumberMnemonics.initialize();
        PhoneNumberMnemonics.solve("1905",0,"",output);
        System.out.println(output);
    }
}
