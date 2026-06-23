package hust.soict.dsai.aims.test.store;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Sci-Fi", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);

 
        System.out.println("--- Test add ---");
        store.addDVD(dvd1);
        store.addDVD(dvd2);
        store.addDVD(dvd3);

        // 4. Test tính năng XÓA ĐĨA (removeDVD)
        System.out.println("\n--- Test remove ---");
        // Xóa thử đĩa dvd2 (Star Wars) đang có trong kho
        store.removeDVD(dvd2);
        
        // Thử xóa lại đĩa dvd2 một lần nữa xem hệ thống có báo lỗi không
        store.removeDVD(dvd2);
    }
}
