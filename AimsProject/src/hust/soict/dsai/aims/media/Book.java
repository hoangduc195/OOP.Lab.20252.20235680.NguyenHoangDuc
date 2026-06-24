package hust.soict.dsai.aims.media;
import java.util.ArrayList;
import java.util.List;
public class Book extends Media {

	private List<String> authors = new ArrayList<String>();
	
	// Phương thức thêm tác giả
    public void addAuthor(String authorName) {
        // Kiểm tra nếu tác giả chưa có trong danh sách thì mới thêm
        if (!authors.contains(authorName)) {
            authors.add(authorName);
            System.out.println("Author '" + authorName + "' has been added.");
        } else {
            System.out.println("Author '" + authorName + "' is already in the list.");
        }
    }

	public List<String> getAuthors() {
		return authors;
	}

	// Phương thức xóa tác giả
    public void removeAuthor(String authorName) {
        // Kiểm tra nếu tác giả đã có trong danh sách thì mới xóa
        if (authors.contains(authorName)) {
            authors.remove(authorName);
            System.out.println("Author '" + authorName + "' has been removed.");
        } else {
            System.out.println("Author '" + authorName + "' not found in the list.");
        }
    }
	public Book() {
		
	}
}
