
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MySQLSample2 {
	
	public static void main(String[] args) throws IOException {
		
		String sql = "";

		
		
		File file = new File("C:\\Users\\training4\\Desktop\\result_SQL.txt");

        FileReader fileReader = new FileReader(file);
        int data;
        while ((data = fileReader.read()) != -1) {
            sql = sql + ((char) data);
        }
     
        // 4.最後にファイルを閉じてリソースを開放する
        fileReader.close();
     
		
		//DB接続用定数
		String DATABASE_NAME = "test";
		String PROPATIES = "?characterEncoding=UTF-8";
		String URL = "jdbc:mySQL://localhost/" + DATABASE_NAME+PROPATIES;
		//DB接続用・ユーザ定数
		String USER = "root";
		String PASS = "root";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement statement = connection.prepareStatement(sql);) {
                          
              ResultSet result = statement.executeQuery();
              
              String kai = "";
              String race_day = "";
              String race_name = "";
              String horse_name = "";
              
              while(result.next()) {
            	  kai = result.getString("回");
            	  race_day = result.getString("開催日");
            	  race_name = result.getString("レース名");
            	  horse_name = result.getString("優勝馬");
                  System.out.println(kai + "\t" + race_day + "\t" + race_name + "\t" + horse_name);          	  
              }
              
              result.close();
              statement.close();
              connection.close();
              
          } catch (SQLException e) {
          
              e.printStackTrace();
              
          }

	}


}
