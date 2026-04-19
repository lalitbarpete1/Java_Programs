package Numbers;

public class ArmStrongNumber {

	public static void main(String[] arg) {
		checkArm(153);
		System.out.println("LOG");

	}

	public static void checkArm(int num) {
		// 123
		// 1 ^3 + 2 ^3 + 3^3 = 123
		int sum = 0;
		int rem;
		int number = num;
		
		while (num > 0) {
			rem = num % 10;
			System.out.println("Reminder" + rem );
			sum = sum + (rem * rem * rem);
			System.out.println(sum);
			num =num/10;
			System.out.println("Next Number is " +num);
			System.out.println(sum);
			
		}
		if (sum == number) {
			System.out.println("Arm ");
		} else
			System.out.println("Not Arm");
	}
}
