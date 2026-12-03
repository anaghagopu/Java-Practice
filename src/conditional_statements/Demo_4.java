package conditional_statements;

//Largest of 3 nos.
public class Demo_4 {
	public static void main(String[] args) {
		int a = 54;
		int b = 976;
		int c = 132;
		if (a >= b && a >= c) {
			System.out.println("a is largest");
		} else if (b >= a && b >= c) {
			System.out.println("b is largest");
		} else {
			System.out.println("c is largest");
		}
	}
}
