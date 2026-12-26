package com.emc;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {
    @Test
    public void returnsExpectedGreeting() {
        assertEquals("Hello EMC Students, welcome to the world of CI/CD", App.greeting());
    }
}
