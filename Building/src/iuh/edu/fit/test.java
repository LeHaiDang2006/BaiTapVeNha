package iuh.edu.fit;

public class test {
    public static void main(String[] args) {
       
        Ban ban = new Ban("B001", ChatLieu.GO, KichCo.LON, 4, 1.2, 2.0);
        System.out.println(ban);

       
        Ghe ghe = new Ghe("G001", ChatLieu.NHUA, KichCo.NHO, 4, true);
        System.out.println(ghe);
    }
}
