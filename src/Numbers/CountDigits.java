package Numbers;

public class CountDigits {

	public static void main(String[] args) {
		checkCountOfDigit(12345);
	}

	public static void  checkCountOfDigit(int n ) {
		int count=0;
		for ( ; n>0; n=n/10 ) 
		{
			count++;
		}
		System.out.println("Digit count is " +count);
	}
}
