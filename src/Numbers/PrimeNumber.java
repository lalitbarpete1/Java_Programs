package Numbers;

public class PrimeNumber {

	public static void main(String[] args) {

		ChechPrime(5);
	}

	public static void ChechPrime(int num) {

		int counter = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				counter++;

			}
		}
		if (counter ==2)
		{
			System.out.println("PRIME");
		}
		else
		    System.out.println("Not Prime");
	}
}