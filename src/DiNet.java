public class DiNet {
    public static String tinhTien(int gioChoi, String loaiMay) {
        if (gioChoi < 0 || gioChoi > 24) {
            return "Input không hợp lệ";
        }

        int gia;
        switch (loaiMay) {
            case "Standard":
                gia = 10000;
                break;
            case "Pro":
                gia = 12000;
                break;
            case "Super":
                gia = 14000;
                break;
            default:
                return "Input không hợp lệ";
        }
        return String.valueOf(gioChoi * gia);
    }
}
