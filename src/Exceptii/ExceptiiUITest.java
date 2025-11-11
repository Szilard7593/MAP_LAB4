package Exceptii;

import static org.junit.jupiter.api.Assertions.*;

public class ExceptiiUITest {
    @org.junit.jupiter.api.Test
    void exceptiiUI() {
        ExceptiiUI e = new ExceptiiUI("test");
        assertEquals("test",e.getMessage());
    }

}