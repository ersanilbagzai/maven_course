package com.techframer.labs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void printsHeadingAndLine() {
        assertEquals("== My tasks ==\n1,BUY BREAD", App.print());
    }
}
