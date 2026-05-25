package program;
import org.junit.jupiter.api.Test;
import java.time.Duration;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class selnmp11 {
	  @Test
	    void testAll() {
	        assertEquals(2, 1 + 1, "Fail: Not equal");
	        assertNotEquals(5, 1 + 1, "Fail: Equal");
	        assertTrue(5 > 0, "Fail: False");
	        assertFalse(0 > 5, "Fail: True");
	        assertNull(null, "Fail: Not null");
	        assertNotNull(new Object(), "Fail: Null");
	        
	        String s = "A";
	        assertSame(s, s, "Fail: Different references");
	        assertNotSame(s, new String("A"), "Fail: Same reference");
	        
	        assertArrayEquals(new int[]{1}, new int[]{1}, "Fail: Array mismatch");
	        assertIterableEquals(List.of(1), List.of(1), "Fail: Iterable mismatch");
	        assertLinesMatch(List.of("\\d+"), List.of("123"), "Fail: Regex mismatch");
	        
	        assertThrows(ArithmeticException.class, () -> { int i = 1 / 0; }, "Fail: No exception");
	        assertDoesNotThrow(() -> { int i = 1 / 1; }, "Fail: Threw exception");
	        assertTimeout(Duration.ofMillis(50), () -> Thread.sleep(5), "Fail: Timeout");
	        
	        assertAll(() -> assertTrue(true), () -> assertEquals(1, 1));
	    }
	}

