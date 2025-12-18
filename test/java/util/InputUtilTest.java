package util;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

class InputUtilTest {

    private final InputStream originalIn = System.in;

    @AfterEach
    void restoreSystemIn() {
        System.setIn(originalIn);
    }

    @Test
    void readInt_shouldReadNumberFromInput() {
        System.setIn(new ByteArrayInputStream("7\n".getBytes()));
        int value = InputUtil.readInt("Enter: ");
        assertEquals(7, value);
    }

    @Test
    void readInt_shouldThrowIfNotNumber() {
        System.setIn(new ByteArrayInputStream("abc\n".getBytes()));
        assertThrows(NumberFormatException.class, () -> InputUtil.readInt("Enter: "));
    }
}

