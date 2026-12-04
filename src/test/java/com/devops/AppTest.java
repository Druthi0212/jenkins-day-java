package com.devops;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {

    @Test
    public void testAddition() {
        App app = new App();

        assertEquals(30, App.add(100, 20));
    }
}
