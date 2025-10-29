import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DiemTest {
    public DiemUltity diemUltity = new DiemUltity();

    @Test
    public void testYeu() {
        Assertions.assertEquals("Yeu", diemUltity.trungBinhCong(4.0,4.0,4.0));
    }

    @Test
    public void testTrungBinh() {
        Assertions.assertEquals("Trung binh", diemUltity.trungBinhCong(6.0, 6.0, 6.0));
    }

    @Test
    public void testGioi() {
        Assertions.assertEquals("Gioi", diemUltity.trungBinhCong(8.0, 8.0, 8.0));
    }

    @Test
    public void testXuatSac() {
        Assertions.assertEquals("Xuat sac", diemUltity.trungBinhCong(9.5, 9.5, 9.5));
    }

    @Test
    public void testNgoaiKhoang() {
        Exception ex = Assertions.assertThrows(IllegalArgumentException.class, () ->
                diemUltity.trungBinhCong(11, 11, 11));
        Assertions.assertEquals("Diem phai trong khoang 0-10", ex.getMessage());
    }
}
