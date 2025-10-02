import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class KiemThuBien {

    @Test
    void testTB1() {
        assertEquals("0", DiNet.tinhTien(0, "Standard"));
    }

    @Test
    void testTB2() {
        assertEquals("0", DiNet.tinhTien(0, "Pro"));
    }

    @Test
    void testTB3() {
        assertEquals("0", DiNet.tinhTien(0, "Super"));
    }

    @Test
    void testTB4() {
        assertEquals("10000", DiNet.tinhTien(1, "Standard"));
    }

    @Test
    void testTB5() {
        assertEquals("12000", DiNet.tinhTien(1, "Pro"));
    }

    @Test
    void testTB6() {
        assertEquals("14000", DiNet.tinhTien(1, "Super"));
    }

    @Test
    void testTB7() {
        assertEquals("120000", DiNet.tinhTien(12, "Standard"));
    }

    @Test
    void testTB8() {
        assertEquals("144000", DiNet.tinhTien(12, "Pro"));
    }

    @Test
    void testTB9() {
        assertEquals("168000", DiNet.tinhTien(12, "Super"));
    }

    @Test
    void testTB10() {
        assertEquals("230000", DiNet.tinhTien(23, "Standard"));
    }

    @Test
    void testTB11() {
        assertEquals("276000", DiNet.tinhTien(23, "Pro"));
    }

    @Test
    void testTB12() {
        assertEquals("322000", DiNet.tinhTien(23, "Super"));
    }

    @Test
    void testTB13() {
        assertEquals("240000", DiNet.tinhTien(24, "Standard"));
    }

    @Test
    void testTB14() {
        assertEquals("288000", DiNet.tinhTien(24, "Pro"));
    }

    @Test
    void testTB15() {
        assertEquals("336000", DiNet.tinhTien(24, "Super"));
    }

    @Test
    void testTB16() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(-1, "Standard"));
    }

    @Test
    void testTB17() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(-1, "Pro"));
    }

    @Test
    void testTB18() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(-1, "Super"));
    }

    @Test
    void testTB19() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(25, "Standard"));
    }

    @Test
    void testTB20() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(25, "Pro"));
    }

    @Test
    void testTB21() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(25, "Super"));
    }

    @Test
    void testTB22() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(5, "VIP"));
    }
}