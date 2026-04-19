package Numbers;

public class CheckNumberPalindromeUsingString {

	public static void main(String arg[]) {

		checknumber(121);
		checknumberp("121");
	}

	public static void checknumber(int num) {
		int rev = 0;
		int rem = 0;
		int temp = num;

		while (num > 0) {
			rem = num % 10;
			rev = (rev * 10) + rem;
			num = num / 10;
		}
		if (temp == rev) {
			System.out.println("Number is palindrome ");
		} else {
			System.out.println("number is not palindrome");
		}
	}

	public static void checknumberp(String num) {

		String str = new StringBuilder(num).reverse().toString();
		System.out.println(str);
		if (num.equals(str)) {
			System.out.println("Palindrome");
		}
	}

}
