package Numbers;

public class ParFactNumber {

	public static void main(String[] args) {
		checkParfactNumber(6);

	}

	static void checkParfactNumber(int n) {
		int sum = 0;

		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}

		if (sum == n)
			System.out.println("Perfect Number");
		else
			System.out.println("Not Perfect");
	}
}
