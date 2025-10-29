public class DiemUltity {
    public String trungBinhCong(double toan, double ly, double hoa) {
        double tong = (toan + ly + hoa) / 3;

        if (tong < 0 || tong > 10) {
            throw new IllegalArgumentException("Diem phai trong khoang 0-10");
        }

        if (tong < 5) {
            return "Yeu";
        } else if (tong >= 5 && tong < 7) {
            return "Trung binh";
        } else if (tong >= 7 && tong < 9) {
            return "Gioi";
        } else {
            return "Xuat sac";
        }
    }
}
