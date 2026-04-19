package Numbers;

public class StrongNumber {

	public static void main(String[] args) {
		chekStrongNumber(145);
	}

	static void chekStrongNumber(int n ) {
		
		
		// 145  1 + 4 + 5

	
		int sum =0;
		int rem ;
		
		while (n>0)
		{
			rem =n%10;
			int fac=1;
			for (int i =1 ; i<=rem;i++)
			{
				fac= fac*i;
			}
				sum =fac+sum;
				
				n = n / 10;
		}
	System.out.println(sum);	
	}
}
