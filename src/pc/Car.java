package pc;

class CarException extends Exception
{
    public CarException(String message) {
        super(message); // 親クラスのコンストラクタでメッセージを設定
    }
}


//車クラス
public class Car
{
   private int num;
   private double gas;
   
   public Car()
   {
      num = 0;
      gas = 0.0;
      System.out.println("車を作成しました。");
   }
   public void setCar(int n, double g) throws CarException
   {
	     if(g < 0)
	     {
	        CarException e = new CarException("ガソリン量エラー");
	        throw e;
	     }
	     else{
	        num = n;
	        gas = g;
	        System.out.println("ナンバーを" + num + "にガソリン量を" + gas + "にしました。");
	     }
   }
   public void show()
   {
      System.out.println("車のナンバーは" + num + "です。");
      System.out.println("ガソリン量は" + gas + "です。");
   }
   // protectedなので他のパッケージから呼べない
   protected String show2()
   {
      return "Show2";
   }
   // protectedで他のパッケージから呼べないshow2を代わりに呼ぶ
   public String show3()
   {
	   return show2();
   }
}