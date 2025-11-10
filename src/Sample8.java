import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class Sample8 {

	public static void main(String[] args) throws IOException {
		//      System.out.println("テストの点数を入力");
		//
		//      BufferedReader br =
		//        new BufferedReader(new InputStreamReader(System.in));
		//
		//      int num;
		//      int sum = 0;
		//      
		//      do {
		//          String str = br.readLine();
		//          num = Integer.parseInt(str);
		//          sum += num;          
		//    	  
		//      } while (num != 0);
		//      
		//      System.out.println("合計：" + sum);

		//	   for (int i = 1; i <= 9; i++) {
		//		   for (int j = 1; j <= 9; j++) {
		//			   System.out.print(i * j + "\t");
		//		   }
		//		   System.out.println(""); 
		//	   }

		//String[] test = new String[] {"aa","bb","cc","dd","ee"};
		String[] test = { "aa", "bb", "cc", "dd", "ee" };
		String[] test2 = new String[5];

		List<String> fruits = new ArrayList<>();
		
		//test2 = test;
		int a = 0;
		for (String test3 : test) {
			fruits.add(test3);
		}
		
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
		
//		test2[0] = "AAA";
//
//		for (int i = 0; i < 5; i++) {
//			System.out.println((i + 1) + "test:" + i + " " + test[i] + "です。");
//		}
//
//		for (int i = 0; i < 5; i++) {
//			System.out.println((i + 1) + "test2:" + i + " " + test2[i] + "です。");
//		}

	}
}
