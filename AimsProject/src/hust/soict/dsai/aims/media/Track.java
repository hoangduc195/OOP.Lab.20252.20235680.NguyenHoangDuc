package hust.soict.dsai.aims.media;

public class Track {
    private String title;
    private int length;

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Track)) {
            return false;
        }
        Track other = (Track) o;
        return this.getTitle().equals(other.getTitle()) && 
               this.getLength() == other.getLength();
    }
    public String getTitle() { return title; }
    public int getLength() { return length; }
}
