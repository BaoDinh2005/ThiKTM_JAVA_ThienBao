package model;

public class TheLoai {

    private int maLoai;
    private String tenLoai;

    public TheLoai() {
    }

    public TheLoai(int maLoai, String tenLoai) {
        this.maLoai = maLoai;
        this.tenLoai = tenLoai;
    }

    public int getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(int maLoai) {
        this.maLoai = maLoai;
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }

    public int getMacd() {
        return maLoai;
    }

    public String getTencd() {
        return tenLoai;
    }

    @Override
    public String toString() {
        return "TheLoai{" + "MaLoai=" + maLoai + ", TenLoai=" + tenLoai + '}';
    }
}
