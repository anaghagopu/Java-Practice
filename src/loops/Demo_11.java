package loops;

//Prime number
public class Demo_11 {
	public static void main(String[] args) {
		int num = 432;
		boolean prime = true;
		if (num <= 1) {
			prime = false;
		} else {
			for (int i = 2; i <= num / 2; i++) {
				if (num % i == 0) {
					prime = false;
					break;
				}
			}
		}
		if (prime) {
			System.out.println("Prime number");
		} else {
			System.out.println("Not prime number");
		}
	}
}
