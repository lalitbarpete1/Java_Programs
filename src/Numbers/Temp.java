package Numbers;

public class Temp {

	public static void main(String[] args) {

		Temp o = new Temp();
		o.test(55, 56, 57);

	}

	void test(int a, int b, int c) {
//Largest of Three Numbers 50 52 53 

		if (a > b && a > c) {
			System.out.println("A is bigger then b and c" + a);
		}

		else if (b > c) {
			System.out.println("B is bigger then a and b" + b);
		} else {
			System.out.println(c);
		}
	}
}
