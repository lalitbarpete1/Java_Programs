package array;

public class Test2 {

	public static void main(String[] args) {

		int[] a = new int[3];
		System.out.println(a); // this will give [I@5ca881b5
		System.out.println(a[0]);

		// ---> a -> [0,0,0]
		
		a[0] = 55;
		a[1] = 55;
		a[2] = 56;
		// a[3]=11;
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		// System.out.println(a[3]); // index out of bound

	}
}
