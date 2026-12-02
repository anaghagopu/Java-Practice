package beginner;

//Swap 2 nos w/o 3rd var
public class Demo_6 {
	public static void main(String[] args) {
		int a = 12;
		int b = 20;
		a = a + b;
		b = a - b;
		a = a - b;

		System.out.println("a= " + a);
		System.out.println("b= " + b);
	}

}
