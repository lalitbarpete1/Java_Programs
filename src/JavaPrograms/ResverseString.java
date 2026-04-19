package JavaPrograms;

public class ResverseString {

	public static void main(String[] args) {

		reverse("i am leaning");

	}

	public static void reverse(String str) {

		// created a blank string
		String rev = "";
		// taken the sprint lenth
		int strlengh = str.length();

		System.out.println("Lenth of String " + str.length());

		// lenth -1 to till 0 applied loop
		for (int i = strlengh - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);
			// taken stored + concnated the last charater
			System.out.println(rev);
		}

	}

	public static void reverseOnSame(String str) {

		// created a blank string
		String rev = "";
		// taken the sprint lenth
		String straarray[] = str.split(str);
		System.out.println(straarray);
		System.out.println(straarray.length);

	}

}
