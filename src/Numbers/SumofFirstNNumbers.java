package Numbers;

public class SumofFirstNNumbers {

	public static void main(String[] args) {

		CheckSum(5);
	}

	static void CheckSum(int n) {
		int sum=0;
		
		for (int i =0; i<=n; i++)
		{
			sum =sum +i;
		}
		System.out.println(sum);
	}
}
