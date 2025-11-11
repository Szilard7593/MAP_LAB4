package Exceptii;

import static org.junit.jupiter.api.Assertions.*;

public class IdDuplicatExceptieTest {
    @org.junit.jupiter.api.Test
    void getId() {
        IdDuplicatExceptie e = new IdDuplicatExceptie("test");
        assertEquals("test",e.getMessage());
    }

}