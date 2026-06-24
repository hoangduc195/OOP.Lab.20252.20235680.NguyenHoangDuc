package hust.soict.dsai.aims.media;
import java.util.Comparator;
import hust.soict.dsai.aims.media.Media;

public class MediaComparatorByTitleCost implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        // So sánh title trước (A-Z)
        int titleResult = m1.getTitle().compareTo(m2.getTitle());
        if (titleResult != 0) return titleResult; // Nếu khác title thì trả về kết quả luôn
        
        // Nếu title bằng nhau, thì so sánh tiếp theo cost (giảm dần)
        return Float.compare(m2.getCost(), m1.getCost());
    }
}

