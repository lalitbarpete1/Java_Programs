package Numbers;

public class EvenorOdd {

	public static void main(String[] args) {
		
		CheckEvenOdd(1);

	}

	static void CheckEvenOdd(int n) {

		if (n%2 ==0)
		{
			System.out.println("Even " +n);
		}
		else {
			System.out.println("ODD " +n );
		}
	}
}
