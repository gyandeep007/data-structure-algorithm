package com.gyan.util;

import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.ReflectionUtils;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilTest {

    @Test
    void swap() {
        String s = "abc";
         assertEquals("cba",StringUtil.swap(s,0,2));

    }
}
