package hust.soict.dsai.aims;

import java.util.*;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.media.*;

public class Aims {
    private static Scanner scanner = new Scanner(System.in);
    private static Store store = new Store();
    private static Cart cart = new Cart();
    public interface Playable {
        public void play();
    }

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); 
            switch (choice) {
                case 1 -> viewStore();
                case 2 -> updateStore();
                case 3 -> seeCart();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    public static void showMenu() {
        System.out.println("\nAIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.print("Please choose a number: 0-1-2-3: ");
    }

    public static void viewStore() {
        // Giả sử Store có phương thức print() hiển thị danh sách
        store.print(); 
        storeMenu();
    }

    public static void storeMenu() {
        System.out.println("\nOptions: ");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.print("Enter title: ");
                String title = scanner.nextLine();
                Media m = store.searchByTitle(title);
                if (m != null) {
                    System.out.println(m.toString());
                    mediaDetailsMenu(m);
                }
            }
            case 2 -> {
                System.out.print("Enter title: ");
                String title = scanner.nextLine();
                Media m = store.searchByTitle(title);
                if (m != null) cart.addMedia(m);
            }
            case 4 -> seeCart();
        }
    }

    public static void mediaDetailsMenu(Media media) {
        System.out.println("1. Add to cart | 2. Play | 0. Back");
        int choice = scanner.nextInt();
        if (choice == 1) cart.addMedia(media);
        else if (choice == 2 && media instanceof Playable) ((Playable)media).play();
    }

    public static void seeCart() {
        cart.print(); // Giả sử Cart có phương thức print()
        cartMenu();
    }

    public static void cartMenu() {
        System.out.println("\nOptions: ");
        System.out.println("1. Filter | 2. Sort | 3. Remove | 4. Play | 5. Place order | 0. Back");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 2 -> { // Sort
                System.out.println("1. By Title | 2. By Cost");
                int sortChoice = scanner.nextInt();
                if (sortChoice == 1) Collections.sort(cart.getItemsOrdered(), Media.COMPARE_BY_TITLE_COST);
                else Collections.sort(cart.getItemsOrdered(), Media.COMPARE_BY_COST_TITLE);
            }
            case 5 -> {
                cart = new Cart(); // Đặt hàng xong thì reset giỏ
                System.out.println("Order created!");
            }
        }
    }
    
    public static void updateStore() {
        System.out.println("1. Add Media | 2. Remove Media");
    }
}
