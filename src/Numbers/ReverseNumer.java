package Numbers;

public class ReverseNumer {

	public static void main(String[] arg) {
		CheckRevNumber(123);
		ReverseNumber2(456);
		ReverseNumber3(8582);
	}

	public static void CheckRevNumber(int num) {

		int rem = 0;
		int rev = 0;

		while (num > 0) {
			rem = num % 10;
			rev = (rev * 10) + rem;
			num = num / 10;

		}
		System.out.println("Reverse of the number is : " + rev);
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
}
