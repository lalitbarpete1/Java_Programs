package Numbers;

public class CheckNumberPalindrome {

	public static void main(String[] args) {
		checknumberPalindrome(343);

	}

	public static void checknumberPalindrome(int n) {

		int reminder = 0;
		int rev = 0;
		int temp = n;

		while (n > 0)

		{
			reminder = n % 10;
			rev = (rev * 10) + reminder;
			n = n / 10;
		}
		if (temp == rev) {
			System.out.println("number is Palindrome ");
		} else {
			System.out.println("Number is not Palindrome");
		}

	}
}
