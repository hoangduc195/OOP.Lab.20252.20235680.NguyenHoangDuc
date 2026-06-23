package hust.soict.dsai.aims.store;

import java.util.ArrayList;
import hust.soict.dsai.aims.media.Media;

public class Store {
    // Sử dụng ArrayList<Media> thay cho mảng cũ
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public void addMedia(Media media) {
        itemsInStore.add(media);
    }

    // 3. Phương thức xóa khỏi kho
    public void removeMedia(Media media) {
        itemsInStore.remove(media);
    }

    // 4. PHƯƠNG THỨC QUAN TRỌNG: Tìm theo tiêu đề
    public Media searchByTitle(String title) {
        for (Media m : itemsInStore) {
            if (m.getTitle().equalsIgnoreCase(title)) {
                return m;
            }
        }
        return null; // Không tìm thấy
    }

    // 5. Phương thức in kho
    public void print() {
        System.out.println("****************STORE***************");
        for (Media m : itemsInStore) System.out.println(m.toString());
        System.out.println("************************************");
    }
}
