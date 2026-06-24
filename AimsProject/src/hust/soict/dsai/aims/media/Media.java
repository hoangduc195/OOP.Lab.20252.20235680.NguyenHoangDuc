package hust.soict.dsai.aims.media;
import java.util.Comparator;

public abstract class Media {
    private int id;
    private String title;
    private String category;
    private float cost;

    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    // Constructor để các lớp con (Book, DigitalVideoDisc) gọi qua super(...)
    public Media(int id, String title, String category, float cost) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }
    @Override
    public boolean equals(Object o) {
     
        if (!(o instanceof Media)) {
            return false;
        }
        Media other = (Media) o;
        return this.getTitle().equals(other.getTitle());
    }

    // Các phương thức Getter (Không có Setter để đảm bảo dữ liệu bất biến)
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public float getCost() {
        return cost;
    }

	public Media() {
		// TODO Auto-generated constructor stub
	}

}
