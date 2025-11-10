class Person {
    private String name;
    private int age;
    
    // コンストラクタ
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // 情報表示メソッド
    public void displayInfo() {
        System.out.println("名前: " + name + ", 年齢: " + age);
    }
}

public class Sample2 {

	public static void main(String[] args) {

        Person person = new Person("鈴木一郎", 25);
        person.displayInfo();
	}
}
