package hust.soict.dsai.aims.cart;

import java.util.ArrayList;
import hust.soict.dsai.aims.media.Media; 
import java.util.List;

public class Cart {
    // Thay mảng cũ bằng ArrayList chứa Media
    private ArrayList<Media> itemsOrdered = new ArrayList<Media>();

 // 2. Phương thức thêm Media
    public void addMedia(Media media) {
        if (!itemsOrdered.contains(media)) {
            itemsOrdered.add(media);
            System.out.println("Added successfully!");
        } else {
            System.out.println("Already in cart!");
        }
    }

    // 3. Phương thức xóa Media
    public void removeMedia(Media media) {
        if (itemsOrdered.remove(media)) {
            System.out.println("Removed successfully!");
        } else {
            System.out.println("Not found!");
        }
    }

    // 4. Phương thức tính tổng tiền
    public float totalCost() {
        float total = 0;
        for (Media m : itemsOrdered) total += m.getCost();
        return total;
    }

    // 5. Phương thức in giỏ hàng (cần cho case "See current cart")
    public void print() {
        System.out.println("****************CART****************");
        for (Media m : itemsOrdered) System.out.println(m.toString());
        System.out.println("Total: " + totalCost());
        System.out.println("************************************");
    }

    public List<Media> getItemsOrdered() {
        return itemsOrdered;
    }
}
