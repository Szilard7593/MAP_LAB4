package Exceptii;

import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExceptiiRepoTest {
    @Test
    public void testExceptiiRepo() {
        ExceptiiRepo e = new ExceptiiRepo("test");
        assertEquals("test",e.getMessage());
    }

}