package conditional_statements;

//
public class Demo_9 {
	public static void main(String[] args) {
		int a = 20;
		int b = 30;
		char opr = '+';
		switch (opr) {
		case '+':
			System.out.println(a + b);
			break;
		case '-':
			System.out.println(a - b);
			break;
		case '*':
			System.out.println(a * b);
			break;
		case '/':
			if (b != 0) {
				System.out.println(a / b);
			} else {
				System.out.println("Cannot divide by 0");
			}
			break;
		default:
			System.out.println("Invalid operator");
		}

	}
}
