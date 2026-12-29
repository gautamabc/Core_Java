package decissionmakingif;

public class ElectricityBillCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			double units = 350;
			if (units <= 100) {
				System.out.println("the bill is" + units * 2);
			}
			else if(units <= 200) {
				System.out.println("the bill is" + units *3);
			}
			else if (units <= 300) {
				System.out.println("the bill is" + units * 5);
			}
			else {
				System.out.println("the bill is" + units * 7);

			}
	}

}
