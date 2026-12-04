package loops;

//Sum of numbers from 1 to n
public class Demo_4 {
	public static void main(String[] args) {
		int n = 13;
		int sum = 0;
		for (int i = 0; i <= n; i++) {
			sum += i;
		}
		System.out.println("Sum= " + sum);
	}
}
