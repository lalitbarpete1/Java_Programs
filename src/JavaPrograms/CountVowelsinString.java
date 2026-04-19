package JavaPrograms;

public class CountVowelsinString {

	public static void main(String[] args) {

		checkVovel("Lalit Barete ABSIII");

	}

	static void checkVovel(String str) {
		int count = 0;

		for (int i = 0; i < str.length(); i++) {
			str =str.toLowerCase();
			char ch=str.charAt(i);
			if (ch=='a' || ch== 'e' || ch=='i' || ch=='o'||ch=='u') {
				count++;
			}
			
		}
		System.out.println(count);
	}

}
