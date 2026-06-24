package hust.soict.dsai.aims.media;

public class DigitalVideoDisc extends Disc implements Playable{

      private String director;
      private int length;
      private static int nbDigitalVideoDiscs = 0; // Biến cấp lớp (Class attribute)

	  public String getDirector() {
		  return director;
	  }
	  public int getLength() {
		  return length;
	  }
	  
	  public DigitalVideoDisc(String title) {
	        super(++nbDigitalVideoDiscs, title, null, 0.0f); // Gọi super, tăng id luôn ở đây
	    }

	    // Constructor 2
	    public DigitalVideoDisc(String title, String category, float cost) {
	        super(++nbDigitalVideoDiscs, title, category, cost);
	    }

	    // Constructor 3
	    public DigitalVideoDisc(String title, String category, String director, float cost) {
	        super(++nbDigitalVideoDiscs, title, category, cost);
	        this.director = director;
	    }

	    // Constructor 4
	    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
	        super(++nbDigitalVideoDiscs, title, category, cost);
	        this.director = director;
	        this.length = length;
	    }
	  @Override
	  public String toString() {
	        // Sử dụng các Getter từ Media để lấy dữ liệu (vì biến là private)
	        return "DVD - " + getTitle() + " - " + getCategory() + " - " 
	                + director + " - " + length + ": " + getCost() + " $";
	    }

	    public boolean isMatch(String title) {
	        if (getTitle() == null || title == null) return false;
	        return getTitle().toLowerCase().contains(title.toLowerCase());
	    }
	@Override
	    public void play() {
	        System.out.println("Playing DVD: " + this.getTitle());
	        System.out.println("DVD length: " + this.getLength());
	    }
}
