package fpoly;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestJUnit {

    @Test
    public void testSetup() {
        String str = "Junit is working fine";
        assertEquals("Junit is working fine", str);
    }
}
