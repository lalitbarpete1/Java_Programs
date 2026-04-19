package Numbers;

public class SumOfDigits {

	public static void main(String[] arg) {
		
		SumOfDigits obj = new SumOfDigits();
		obj.checkSumOfDigits(123456);
		
	}

	void checkSumOfDigits(int n) {

		int sum =0;
		int rem;
		// 123  = 1 +2+3
		while (n>0)
		{
			rem = n%10;
			sum = rem +sum;
			n =n/10;
		}
		System.out.println(sum);
	}
}
