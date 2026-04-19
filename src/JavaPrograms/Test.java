package JavaPrograms;

public class Test {

	public static void main(String[] args) {

		revString("i Love my india ");
	}

	static void revString(String str)

	{// rev and compare

		String rev = "";

		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);
		}

		System.out.println(rev);
		if (rev.equals(str)) {
			System.out.println("String is palindrome");
		} else {
			System.out.println("String is not Panindrome");

		}
	}

}
