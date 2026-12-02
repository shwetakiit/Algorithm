/**
 * @author Shweta Kumari
 *2026-11-26
 */
package kumari.shweta.subarray;

/**
 * Find the sum of all sub array.
 *
 */
public class FindSumOfAllSubArraySum {

	/**
	 * @param arr Brute force approach --TC O(N^2)
	 */
	private static void printAllSubArraySum(int[] arr) {
		int N = arr.length;
		int totalSum = 0;
		for (int i = 0; i < N; i++) {
			int sum = 0;
			for (int j = i; j < N; j++) {
				sum = sum + arr[j];
				totalSum += sum;
			}
		}
		System.out.println("Total sum of sub array sum is " + totalSum);
	}

	/**
	 * @param arr Using contribution technique
	 */
	private static int usingContributionTechnique(int[] arr) {
		int sum = 0;
		int N = arr.length;

		for (int i = 0; i < N; i++) {
			sum = sum + (i + 1) * (N - i) * arr[i];
		}
		return sum;
	}

	public static void main(String[] args) {
		int arr[] = { 3, 2, -1, 5 };
		printAllSubArraySum(arr);
		System.out.println("Using contribution technique..." + usingContributionTechnique(arr));

	}
}
