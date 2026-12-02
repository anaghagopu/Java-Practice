package beginner;

//Convert days into years,weeks and days
public class Demo_10 {
	public static void main(String[] args) {
		int days = 745;
		int years = days / 365;
		int remainingdays = days % 365;
		int weeks = remainingdays / 7;
		int remainingweeks = weeks % 7;

		System.out.println("Years= " + years + " Weeks= " + weeks + " Days= " + remainingweeks);
	}
}
