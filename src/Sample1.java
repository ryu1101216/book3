// Main.java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Sample1 {
    private static final String JDBC_URL = "jdbc:h2:tcp://localhost/~/test";  // カレントディレクトリに testdb.mv.db が作成される
    private static final String USER = "sa";
    private static final String PASS = "";

    public static void main(String[] args) throws IOException {
        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASS)) {
            System.out.println("H2 DB に接続しました。");
            
            
            BufferedReader br =
                    new BufferedReader(new InputStreamReader(System.in));
            
            System.out.println("名前を入力：");
            String str = br.readLine();
            
            
            String selectSql = "SELECT * FROM CUSTOMER WHERE LOGIN LIKE \'" + str + "%\';";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectSql)) {
                while (rs.next()) {
                    int id = rs.getInt("ID");
                    String login = rs.getString("LOGIN");
                    String password = rs.getString("PASSWORD");

                    if (login.equals("ayukawa")) {
                    	System.out.printf("あゆかわ" + "\n");
                    }
                                      
                    System.out.printf(id + " " + login + " " + password + "\n");
                }
            }    
            
               
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
}