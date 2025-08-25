package main.test;
import org.junit.Test;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

public class YourClassTest {

    @Test
    public void testSomeMethod() {
        YourClass obj = new YourClass();
        // Replace with actual method and expected value
        int result = obj.someMethod();
        assertEquals(expectedValue, result);
    }

    @Test
    public void testAnotherMethod() {
        YourClass obj = new YourClass();
        // Replace with actual method and expected value
        String result = obj.anotherMethod();
        assertEquals(expectedString, result);
    }
}