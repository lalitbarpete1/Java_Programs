package JavaPrograms;

public class CountVowelsAndConsonants {

	public static void main(String[] args) {

		String sr = "Hello  QQ@@@@@!@@@#$^ggAA";
		int ln = sr.length();
		int countvovel = 0;
		int countcons = 0;
		char ch;
		for (int i = 0; i < ln; i++)

		{
			ch = Character.toLowerCase(sr.charAt(i));
			if (Character.isLetter(ch)) {
				if (ch == 'a' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'e') {
					countvovel++;

				} else {
					countcons++;
				}
			}
		}
		System.out.println(countvovel);
		System.out.println(countcons);
	}
}
