/**
 * @author Shweta Kumari
 *2026-12-15
 */
package kumari.shweta.string;

/**
 * Given a string s, sort the string in ascending order. String s =
 * "efabebcbfacaza"; Output -->aaaabbbcceeffz
 */
public class SortInAlphabeliticalOrder {

	/**
	 * @param str Brute force approach TC -> 26*N --> N count of that character
	 */
	private static void sortByAlphabeticalOrder(String str) {
		for (int i = 97; i <= 122; i++) {
			int count = 0;
			for (int j = 0; j < str.length(); j++) {
				if (str.charAt(j) == i) {
					count++;
				}
			}
			for (int k = 0; k < count; k++) {
				System.out.print((char) i);
			}
		}

	}

	/**
	 * @param str
	 */
	private static void sortByAlphabeticalOrderV2(String str) {
		int frequency[] = new int[26];
		for (int i = 0; i < str.length(); i++) {
			frequency[str.charAt(i) - 97]++;
		}

		for (int i = 97; i <= 122; i++) {
			int countOfChar = frequency[i - 97];
			for (int k = 0; k < countOfChar; k++) {
				System.out.print((char) i);
			}
		}

	}

	public static void main(String[] args) {
		String str = "efabebcbfacaza";
		sortByAlphabeticalOrder(str);
		System.out.println("\n" + "Optmized approach" + "\n");
		sortByAlphabeticalOrderV2(str);

	}

}
