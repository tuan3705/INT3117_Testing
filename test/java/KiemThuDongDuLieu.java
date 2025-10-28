import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class KiemThuDongDuLieu {

    @Test
    void DT1() {
        assertEquals("100000", DiNet.tinhTien(10, "Standard"));
    }

    @Test
    void DT2() {
        assertEquals("120000", DiNet.tinhTien(10, "Pro"));
    }

    @Test
    void DT3() {
        assertEquals("140000", DiNet.tinhTien(10, "Super"));
    }

    @Test
    void DT4() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(10, "Vip"));
    }

    @Test
    void DT5() {
        assertEquals("Input không hợp lệ", DiNet.tinhTien(-1, "Standard"));
    }
}
