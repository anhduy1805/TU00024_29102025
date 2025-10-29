import org.junit.jupiter.api.*;

public class BaiHatTest {
    protected static BaiHat baiHat;
    private BaiHatService service;

    @BeforeEach
    public void setUp(){
        service = new BaiHatService();
    }

    @Test
    public void testAddNormal() {
        baiHat = new BaiHat("BH01", "Anh Nang", "Min", 3.50f, "Pop");
        int original_size = service.baiHats.size();
        service.addBaiHat(baiHat);
        Assertions.assertNotEquals(original_size, service.baiHats.size());
    }

    @Test
    public void testBienDuoiHopLe() {
        baiHat = new BaiHat("BH02", "Mat Troi", "Den", 2.00f, "Ballad");
        int original_size = service.baiHats.size();
        service.addBaiHat(baiHat);
        Assertions.assertEquals(2.00f, baiHat.getThoiLuong());
        Assertions.assertNotEquals(original_size, service.baiHats.size());
    }

    @Test
    public void testBienTrenHopLe() {
        baiHat = new BaiHat("BH03", "Duong Ve Nha", "Den", 5.59f, "Pop");
        int original_size = service.baiHats.size();
        service.addBaiHat(baiHat);
        Assertions.assertEquals(5.59f, baiHat.getThoiLuong());
        Assertions.assertNotEquals(original_size, service.baiHats.size());
    }

    @Test
    public void testNhoHonBienDuoi() {
        baiHat = new BaiHat("BH04", "Tinh Yeu Mau Nang", "Hoang Dung", 1.99f, "Ballad");
        int original_size = service.baiHats.size();
        Exception ex = Assertions.assertThrows(IllegalArgumentException.class, () -> service.addBaiHat(baiHat));
        Assertions.assertEquals("Thoi luong toi thieu la 2:00p", ex.getMessage());
        Assertions.assertEquals(original_size, service.baiHats.size());
    }

    @Test
    public void testLonHonBienTren() {
        baiHat = new BaiHat("BH05", "Loai Anh", "AMEE", 5.60f, "Pop");
        int original_size = service.baiHats.size();
        Exception ex = Assertions.assertThrows(IllegalArgumentException.class, () -> service.addBaiHat(baiHat));
        Assertions.assertEquals("Thoi luong toi da la 5:59p", ex.getMessage());
        Assertions.assertEquals(original_size, service.baiHats.size());
    }

    @Test
    public void testTruongBiTrong() {
        baiHat = new BaiHat("", "", "", null, "");
        int original_size = service.baiHats.size();
        Exception ex = Assertions.assertThrows(IllegalArgumentException.class, () -> service.addBaiHat(baiHat));
        Assertions.assertEquals("Cac truong khong duoc de trong", ex.getMessage());
        Assertions.assertEquals(original_size, service.baiHats.size());
    }

    @Test
    public void testMaBaiHatTrung() { // đổi tên cho đúng domain
        BaiHat bh1 = new BaiHat("BH06", "Nguoi Am Phu", "OSAD", 3.20f, "Rap");
        BaiHat bh2 = new BaiHat("BH06", "Tinh Ban Dieu Ky", "AMEE", 3.30f, "Pop");
        service.addBaiHat(bh1);
        Exception ex = Assertions.assertThrows(IllegalArgumentException.class, () -> service.addBaiHat(bh2));
        Assertions.assertEquals("Ma da ton tai", ex.getMessage());
        Assertions.assertEquals(1, service.baiHats.size());
    }

    @AfterEach
    public void tearDown(){
        baiHat = null;
    }
}
