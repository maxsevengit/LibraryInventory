import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LibraryInventory {

    // ✅ ADD BOOK
    public boolean addBook(Book book) {
        String sql = "INSERT INTO books(title, author, price, quantity) VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, (int) book.getPrice());   // ✅ price is INT in DB
            ps.setInt(4, book.getQuantity());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ VIEW ALL BOOKS
    public List<Book> viewAllBooks() {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Book b = new Book(
                        rs.getInt("bookid"),     // ✅ FIXED
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("price"),     // ✅ INT
                        rs.getInt("quantity")
                );
                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ FIND BY ID
    public Optional<Book> findBookById(String id) {
        String sql = "SELECT * FROM books WHERE bookid = ?";   // ✅ FIXED

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(id));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Book b = new Book(
                        rs.getInt("bookid"),     // ✅ FIXED
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("price"),
                        rs.getInt("quantity")
                );
                return Optional.of(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    // ✅ UPDATE PRICE
    public boolean updatePrice(String id, double price) {
        String sql = "UPDATE books SET price = ? WHERE bookid = ?";  // ✅ FIXED

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, (int) price);        // ✅ INT
            ps.setInt(2, Integer.parseInt(id));

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ UPDATE QUANTITY
    public boolean updateQuantity(String id, int quantity) {
        String sql = "UPDATE books SET quantity = ? WHERE bookid = ?";  // ✅ FIXED

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, Integer.parseInt(id));

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ DELETE BOOK
    public boolean deleteBook(String id) {
        String sql = "DELETE FROM books WHERE bookid = ?";   // ✅ FIXED

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(id));
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ SEARCH BY TITLE
    public List<Book> searchByTitle(String title) {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE title ILIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + title + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Book b = new Book(
                        rs.getInt("bookid"),   // ✅ FIXED
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("price"),
                        rs.getInt("quantity")
                );
                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ TOTAL BOOK COUNT
    public int getBookCount() {
        String sql = "SELECT COUNT(*) FROM books";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}