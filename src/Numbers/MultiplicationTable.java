package Numbers;

public class MultiplicationTable {

	public static void main(String[] args) {

		checkMultipication(5);
	}

	static void checkMultipication(int n) {

		for (int i = 1; i <= 10; i++) {
			System.out.println(n + " * " + i + " = " + (n * i));
		}

	}

}
