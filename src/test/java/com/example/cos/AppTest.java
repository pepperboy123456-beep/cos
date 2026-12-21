package com.example.cos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AppTest {
    @Test
    void greetsByName() {
        assertEquals("Hello, World!", App.greeting("World"));
        assertEquals("Hello, Ada!", App.greeting("  Ada  "));
    }

    @Test
    void rejectsMissingNames() {
        assertThrows(IllegalArgumentException.class, () -> App.greeting(null));
        assertThrows(IllegalArgumentException.class, () -> App.greeting("  "));
    }
}
