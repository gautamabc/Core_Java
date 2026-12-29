package decissionmakingif;
import java.util.Scanner ;

public class PositiveNegativeZero {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int number = sc.nextInt();
			if (number > 0 ) {
				System.out.print("its postive");
			}
			else if (number == 0) {
					System.out.println("its a zero");
			}
			else {
				System.out.println("its negative");
			}
		}	
		
}
