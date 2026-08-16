package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloTest {

    @Test
    @DisplayName("文字列の等価テスト")
    void testSample() {
        String expected = "Hello JUnit 5";
        String actual = "Hello JUnit 5";
        
        assertEquals(expected, actual, "文字列が一致すること");
    }
}