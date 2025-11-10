package com.example;

import org.junit.Assert;
import org.junit.Test;

public class AppTest {
    @Test
    public void testGreet() {
        Assert.assertEquals("Hello, John", App.greet("John"));
    }
}
