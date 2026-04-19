package Numbers;

public class LargestofThreeNumbers {

	public static void main(String[] args) {

		checkMaxNumber(55, 45, 42);
	}

	static void checkMaxNumber(int a, int b, int c) {

		if (a > b && a > c) {
			System.out.println(a);
		} else if (b > c) {
			System.out.println(b);
		} else {
			System.out.println(c);
		}
	}
}
