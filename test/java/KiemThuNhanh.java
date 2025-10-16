import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class KiemThuNhanh {

    @Test
    void testT1() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(-1, "Standard"));
    }

    @Test
    void testT2() {
        assertEquals("100000", DiNet.tinhTien(10, "Standard"));
    }

    @Test
    void testT3() {
        assertEquals("120000", DiNet.tinhTien(10, "Pro"));
    }


    @Test
    void testT4() {
        assertEquals("140000", DiNet.tinhTien(10, "Super"));
    }

    @Test
    void testT5() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(10, "vip"));
    }
}