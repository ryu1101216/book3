import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class test4
{
   public static void main(String[] args) throws IOException
   {
      System.out.println("整数を入力してください。");

      BufferedReader br =
        new BufferedReader(new InputStreamReader(System.in));

	   int[] test = new int[5];
	   int max = 0;
	   
	   System.out.println("5人のテストの点数を入力して下さい。");
	   
	   for (int i = 0; i < 5; i++) {
		   String str = br.readLine();
		   test[i] = Integer.parseInt(str);
		   if (test[i] > max) {
			   max = test[i];
		   }
	   }

	   for (int i = 0; i < 5; i++) {
		   System.out.println((i + 1) + "人目のテストの点数は" + test[i] + "です。");
	   }
	   
	   System.out.println("最高点は" + max + "です。");
   }
}