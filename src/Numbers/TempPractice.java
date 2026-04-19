package Numbers;

public class TempPractice {

	public static void main(String[] arg) {
		checkReverse(123);
		ReverseNumber2(456);
		ReverseNumber3(8582);
		checkPrime(5);
		checkPlindrome(121);
		checkArm(153);

	}

	public static void checkReverse(int n) {
		int rev = 0;
		int temp = n;
		int rem;
		while (n > 0) {
			rem = n % 10;
			rev = (rev * 10) + rem;
			n = n / 10;
		}

		System.out.println(rev + "   " + temp);
	}

	public static void ReverseNumber2(int n) {

		int temp = n;
		int rev = 0;
		int rem;

		for (; n > 0; n = n / 10) {
			rem = n % 10;
			rev = rev * 10 + rem;
		}
		System.out.println(rev + "   " + temp);
	}

	public static void ReverseNumber3(int num) {

		StringBuilder sb = new StringBuilder(String.valueOf(num));
		System.out.println("Reverse Number = " + sb.reverse());
	}

	public static void checkPrime(int n) {
		int counter = 0;

		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				counter++;
				System.out.println(counter);
			}
		}
		if (counter == 2) {
			System.out.println("Prime");
		} else {
			System.out.println("Not a Prime");

		}
	}

	public static void checkPlindrome(int n) {
		int temp = n;
		int rem;
		int rev = 0;
		while (n > 0) {
			rem = n % 10;
			rev = (rev * 10) + rem;
			n = n / 10;
		}

		if (temp == n) {
			System.out.println(rev + "Palindrome of " + temp);
		} else {
			System.out.println(rev + "  Not Palindrome of " + temp);
		}

	}

	public static void checkArm(int n) {

		// 123 = 1 , 2 , 3
		int temp = n;
		int rem;
		int Arm = 0;
		while (n > 0) {
			rem = n % 10;
			Arm = Arm + (rem * rem * rem);
			n = n / 10;
		}

		if (temp == Arm) {
			System.out.println(Arm +"  is ARM of " + temp);
			
		}
		else 
		{
			System.out.println(Arm +"  is Not ARM of " + temp);
		}
	}
}