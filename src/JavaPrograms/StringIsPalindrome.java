package JavaPrograms;

public class StringIsPalindrome {

	public static void main(String[] args) {

		StringIsPalindrome a = new StringIsPalindrome();
		// a.checkstringIsPalindrome();
		a.checkstringBufferIsPalindrome();
	}

	public void checkstringIsPalindrome() {

		String sr = "madam";
		int lenth = sr.length();
		String rev = "";

		for (int i = lenth - 1; i >= 0; i--) {

			System.out.println(i);
			rev = rev + sr.charAt(i);
			System.out.println(rev);
		}

		System.out.println("Rev String is " + rev);

		// In Java, == compares object references, not string values.
		if (sr.equals(rev)) {
			
			System.out.println("True");

		} else
			System.out.println("false");
	}

	public void checkstringBufferIsPalindrome() {
		String sr = "madem";

		StringBuffer sb = new StringBuffer(sr);
		sb.reverse().toString();

		if (sr.equals(sr)) {
			System.out.println("true");
		} else {
			System.out.println("False");
		}
	}

	// take the undersanding 
	public void twopointers() {
		String sr = "madam";
		boolean isPalindrome = true;

		for (int i = 0; i < sr.length() / 2; i++) {
			if (sr.charAt(i) != sr.charAt(sr.length() - 1 - i)) {
				isPalindrome = false;
				break;
			}
			System.out.println(isPalindrome);
		}
	}
}

