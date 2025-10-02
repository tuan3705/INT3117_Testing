import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class KiemThuBangQuyetDinh {

    @Test
    void testR1() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(-5, "Standard"));
    }

    @Test
    void testR2() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(-5, "Pro"));
    }

    @Test
    void testR3() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(-5, "Super"));
    }

    @Test
    void testR4() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(-5, "Vip"));
    }

    @Test
    void testR5() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(25, "Standard"));
    }

    @Test
    void testR6() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(25, "Pro"));
    }

    @Test
    void testR7() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(25, "Super"));
    }

    @Test
    void testR8() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(25, "Vip"));
    }

    @Test
    void testR9() {
        assertEquals("150000", DiNet.tinhTien(15, "Standard"));
    }

    @Test
    void testR10() {
        assertEquals("180000", DiNet.tinhTien(15, "Pro"));
    }

    @Test
    void testR11() {
        assertEquals("210000", DiNet.tinhTien(15, "Super"));
    }

    @Test
    void testR12() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(15, "Vip"));
    }
}