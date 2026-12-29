package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class ChuoiTienIchTest {

    private final ChuoiTienIch tienIch = new ChuoiTienIch();

    @Test
    public void testDaoNguoc() {
        assertEquals("cba", tienIch.daoNguoc("abc"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"aba", "Level", "radar", "x"})
    public void testLaDoiXung(String s) {
        assertTrue(tienIch.laDoiXung(s));
    }

    @ParameterizedTest
    @CsvSource({"java, 2", "fpoly, 2", "xyz, 1", "bcd, 0"})
    public void testDemNguyenAm(String s, int mongDoi) {
        assertEquals(mongDoi, tienIch.demNguyenAm(s));
    }
}
