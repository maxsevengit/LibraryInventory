public class TestDB {
    public static void main(String[] args) {

        var con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("✅ PostgreSQL Connected Successfully!");
        } else {
            System.out.println("❌ Connection Failed");
        }
    }
}