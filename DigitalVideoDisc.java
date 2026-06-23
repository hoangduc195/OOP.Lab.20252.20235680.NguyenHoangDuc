package hust.soict.dsai.aims.disc;

public class DigitalVideoDisc {
      private String title;
      private String category;
      private String director;
      private int length;
      private float cost;
      private static int nbDigitalVideoDiscs = 0; // Biến cấp lớp (Class attribute)
      private int id;                             // Biến cấp thực thể (Instance attribute)

      // Thêm hàm getId() để lấy mã định danh ra dùng/in kiểm tra
      public int getId() {
          return this.id;
      }
	  
      public String getTitle() {
		  return title;
	  }
	  public String getCategory() {
		  return category;
	  }
	  public String getDirector() {
		  return director;
	  }
	  public int getLength() {
		  return length;
	  }
	  public float getCost() {
		  return cost;
	  }
	  public void setTitle(String title) {
		  this.title = title;
	  }
	  
	  public DigitalVideoDisc(String title) {
		super();
		this.title = title;
		nbDigitalVideoDiscs++;
        this.id = nbDigitalVideoDiscs;
	}
	  public DigitalVideoDisc(String title, String category, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.cost = cost;
		nbDigitalVideoDiscs++;
        this.id = nbDigitalVideoDiscs;
	}
	  public DigitalVideoDisc(String title, String category, String director, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.director = director;
		this.cost = cost;
		nbDigitalVideoDiscs++;
        this.id = nbDigitalVideoDiscs;
	}
	  public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.director = director;
		this.length = length;
		this.cost = cost;
		nbDigitalVideoDiscs++;
        this.id = nbDigitalVideoDiscs;
	  }
	  @Override
	    public String toString() {
	        return "DVD - " + this.title + " - " + this.category + " - " 
	                + this.director + " - " + this.length + ": " + this.cost + " $";
	    }

	    public boolean isMatch(String title) {
	        if (this.title == null || title == null) {
	            return false;
	        }
	        return this.title.toLowerCase().contains(title.toLowerCase());
	    } 
}
