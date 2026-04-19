package JavaPrograms;

public class ResverseStringOnSamePlace {

	public static void main(String[] args) {

		//reverseOnSame("i am leaning");
		resverseStringBuilders("I LOVE MY INDIA");

	}

	public static void reverseOnSame(String str) {

		// created a blank string
		String rev = "";
		// taken the sprint length
		String[] arr = str.split(" ");
		System.out.println(arr.length);

		for (int i = 0; i < arr.length; i++) {

			for (int j = (arr[i].length() - 1); j >= 0; j--) {
				rev = rev + arr[i].charAt(j);

			}
			rev = rev + " ";
			    		

		}
		System.out.println(rev);
	}
	// Reverse string using StringBuilder 
	
	public static void  resverseStringBuilders(String str)
	{
		
		StringBuilder sb = new StringBuilder(str);
		sb.reverse();
		System.out.println(sb+ "  "+sb.append(""
				+ " "));
		
		System.out.println(str);

	
	}
	

}
