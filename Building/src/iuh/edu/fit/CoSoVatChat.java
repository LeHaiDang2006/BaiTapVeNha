package iuh.edu.fit;

public abstract class CoSoVatChat {
    protected String ma;       // Ví dụ: B001, G001
    protected ChatLieu chatLieu;
    protected KichCo kichCo;
    protected int soChan;

    // Constructor
    public CoSoVatChat(String ma, ChatLieu chatLieu, KichCo kichCo, int soChan) {
        setMa(ma);
        setChatLieu(chatLieu);
        setKichCo(kichCo);
        setSoChan(soChan);
    }

    // Getter & Setter với kiểm tra ràng buộc
    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        if (ma == null || ma.isEmpty()) {
            throw new IllegalArgumentException("Mã không được rỗng!");
        }
        this.ma = ma;
    }

    public ChatLieu getChatLieu() {
        return chatLieu;
    }

    public void setChatLieu(ChatLieu chatLieu) {
        if (chatLieu == null) {
            throw new IllegalArgumentException("Chất liệu không hợp lệ!");
        }
        this.chatLieu = chatLieu;
    }

    public KichCo getKichCo() {
        return kichCo;
    }

    public void setKichCo(KichCo kichCo) {
        if (kichCo == null) {
            throw new IllegalArgumentException("Kích cỡ không hợp lệ!");
        }
        this.kichCo = kichCo;
    }

    public int getSoChan() {
        return soChan;
    }

    public void setSoChan(int soChan) {
        if (soChan < 0) {
            throw new IllegalArgumentException("Số chân phải >= 0!");
        }
        this.soChan = soChan;
    }

    // Abstract method
    public abstract double canNang();

    @Override
    public String toString() {
        return "Mã: " + ma + ", Chất liệu: " + chatLieu +
               ", Kích cỡ: " + kichCo + ", Số chân: " + soChan;
    }
}
