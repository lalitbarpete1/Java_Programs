package Numbers;

public class Factorial {
	
	public static void main(String[] args) {
		checkFactorial(500);
	}

	public static void checkFactorial(Integer n)
	{
		// 5 = 5*4*3*2*1 
		
		int fact=1;
		
		for (int i =1 ; i <=n; i++)
		{
			fact=fact*i;
		}
		System.out.println(fact);
		
		
	}
}
