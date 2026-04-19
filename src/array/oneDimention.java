package array;

public class oneDimention {

	public static void main(String[] args) {
		//
		int[] a = new int[3];
		for (int i = 1; i < a.length; i++)

		{
			System.out.println(a[i]);

		}
		System.out.println(a);
		System.out.println(a.hashCode());
		System.out.println(a.length);

		int[] b = new int[0];
		System.out.println(b.length); // output 0

		// int[] c = new int[-5];
		// System.out.println(c.length); //va.lang.NegativeArraySizeException: -5

		int[] d = new int['a'];
		byte dy = 10;
		int[] e = new int[dy];
		System.out.println(e);

	}

}
