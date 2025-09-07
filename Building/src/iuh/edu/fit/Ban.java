package iuh.edu.fit;

public class Ban extends CoSoVatChat {
    private double doRong;
    private double doDai;

    public Ban(String ma, ChatLieu chatLieu, KichCo kichCo, int soChan,
               double doRong, double doDai) {
        super(ma, chatLieu, kichCo, soChan);
        this.doRong = doRong;
        this.doDai = doDai;
    }

    public double getDoRong() {
        return doRong;
    }

    public void setDoRong(double doRong) {
        if (doRong <= 0) throw new IllegalArgumentException("Độ rộng phải > 0!");
        this.doRong = doRong;
    }

    public double getDoDai() {
        return doDai;
    }

    public void setDoDai(double doDai) {
        if (doDai <= 0) throw new IllegalArgumentException("Độ dài phải > 0!");
        this.doDai = doDai;
    }

    @Override
    public double canNang() {
        return soChan * 10 + doRong * doDai * 10;
    }

    @Override
    public String toString() {
        return super.toString() + ", Bàn [Rộng=" + doRong +
               ", Dài=" + doDai + ", Cân nặng=" + canNang() + "]";
    }
}
