import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    protected BaiHat baiHat = new BaiHat("Ma 01", "Thien Ly Oi", "J97", 3.5f, "Tinh Cam");

    public List<BaiHat> baiHats = new ArrayList<>();

    public BaiHat getBaiHat() {
        return baiHat;
    }

    public void addBaiHat(BaiHat baiHat) {
        if (baiHat.getMa().equals("")
                || baiHat.getTen().equals("")
                || baiHat.getTenCaSi().equals("")
                || baiHat.getThoiLuong() == null
                || baiHat.getTheLoai().equals("")) {
            throw new IllegalArgumentException("Cac truong khong duoc de trong");
        }

        for (BaiHat bh: baiHats) {
            if (bh.getMa().equals(baiHat.getMa())){
                throw new IllegalArgumentException("Ma da ton tai");
            }
        }

        if (baiHat.getThoiLuong() < 2.0f) {
            throw new IllegalArgumentException("Thoi luong toi thieu la 2:00p");
        }

        if (baiHat.getThoiLuong() > 5.59f) {
            throw new IllegalArgumentException("Thoi luong toi da la 5:59p");
        }

        baiHats.add(baiHat);
    }
}
