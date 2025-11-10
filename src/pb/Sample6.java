package pb;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import pc.Car;

public class Sample6 {
	public static void main(String args[]) throws IOException {
		
		boolean end_flag = true;

		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("車のナンバーを入力してください。");
			int a = Integer.parseInt(br.readLine());
			System.out.println("ガソリン量を入力してください。");
			double b = Double.parseDouble(br.readLine());
 
			Car car1 = new Car();
			car1.setCar(a, b);
			car1.show();
			System.out.println(car1.show3());	
		}
		
		catch (NumberFormatException e) {
			System.out.println("数値型のエラー：" + e);	
			end_flag = false;
		}
		
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("配列要素のエラー：" + e);	
			end_flag = false;
		}
		
		catch (Exception e) {
			System.out.println("その他のエラー：" + e);	
			end_flag = false;
		}
		
		finally {
			if (end_flag) {
				System.out.println("正常終了");	
			}
			else {
				System.out.println("異常終了");
			}
		}
	}
}
