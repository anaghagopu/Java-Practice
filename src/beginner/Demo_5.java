package beginner;

//Swap 2 nos using a 3rd var
public class Demo_5 {
	public static void main(String[] args) {
		int a = 12;
		int b = 20;
		int temp = a;
		a = b;
		b = temp;

		System.out.println("a= " + a);
		System.out.println("b= " + b);
	}
}
