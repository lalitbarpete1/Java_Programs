package Numbers;

public class SwapNumber {

	public static void main(String[] args) {

		doswapNumber(10, 15);
		swatwithout(10,15);
	}

	static void doswapNumber(int a, int b) {
		int temp;

		temp = a;

		a = b;
		b = temp;
		System.out.println(a + "  " + b);
	}

	static void swatwithout(int a, int b) {

		//10, 15
		a = a+b; //25
		b=a-b; //25-15
		a=a-b;//25-15
		System.out.println(a + "  " + b);
	}
}
