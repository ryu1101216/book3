import java.io.IOException;

public class test5 {

	public static void main(String[] args) throws IOException {

//		System.out.println("繰り返し回数を入力");
//
//		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//		String str;
//		str = br.readLine();
//		int num1 = Integer.parseInt(str);
//		int num2 = 0;

		System.out.println("******\n問題1\n******");
		for (int i = 1; i <= 50; i++) {
			if ((i % 2) == 0 && (i % 3) == 0) {
				System.out.println(i);
			}
		}
		
		System.out.println("\n******\n問題2\n******");
		for (int i = 1; i <= 100; i++) {
			if ((i % 5) == 0 || (i % 7) == 0) {
				System.out.println(i);
			}
		}	
		
		System.out.println("*\n******\n問題3\n******");
		for (int i = 1; i <= 100; i++) {
			if (i < 10 || i >= 90) {
				System.out.println(i);
			}
		}		

		System.out.println("\n******\n問題4\n******");
		for (int i = 1; i <= 30; i++) {
			if ((i % 3) != 0) {
				System.out.println(i);
			}
		}			
		
		System.out.println("\n******\n問題5\n******");
		for (int i = 1; i <= 100; i++) {
			if (((i % 5) == 0 && (i % 2) == 0) && (i % 20) != 0) {
				System.out.println(i);
			}
		}		
		
		
	}

}
