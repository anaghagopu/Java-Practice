package loops;

//Factorial of a number
public class Demo_6 {
	public static void main(String[] args) {
		int num = 5;
		long factorial = 1;
		for (int i = 1; i <= num; i++) {
			factorial = factorial * i;
		}
		System.out.println("Factorial= " + factorial);
	}
}
