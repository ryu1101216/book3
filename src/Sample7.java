// Main.java
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Sample7 {
    private static final String JDBC_URL = "jdbc:h2:tcp://localhost/~/test";  // カレントディレクトリに testdb.mv.db が作成される
    private static final String USER = "sa";
    private static final String PASS = "";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASS)) {
            System.out.println("H2 DB に接続しました。");
            
            String selectSql = "SELECT * FROM HORSE";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectSql)) {
                while (rs.next()) {
                    int horse_id = rs.getInt("HORSE_ID");
                    String horse_name = rs.getString("HORSE_NAME");
                    Date birth_day = rs.getDate("BIRTH_DAY");
                    String hair_coler = rs.getString("HAIR_COLER");
                    String sex = rs.getString("SEX");
                    String sex_name;
                    
                                      
                    if (sex.equals("M")) {
                    	sex_name = "牡";
                    }
                    else if (sex.equals("F")) {
                    	sex_name = "牝";
                    }
                    else {
                    	sex_name = "ｾﾝ";
                    }
                    
                    String hair;
                    
                    switch (hair_coler) {
                    case "KUR":
                    	hair = "栗毛";
                        break;
                    case "KAG":
                    	hair = "鹿毛";
                        break;
                    default:
                    	hair = "その他";
                	}
                    
                    
                    System.out.printf(horse_id + " " + horse_name + " " + birth_day + " "+ sex_name + " " + hair + "\n");
                }
            }    
            
               
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
}