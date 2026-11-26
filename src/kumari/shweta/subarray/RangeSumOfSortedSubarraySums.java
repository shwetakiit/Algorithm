/**
 * @author Shweta Kumari
 *2026-11-25
 */
package kumari.shweta.subarray;
import java.util.Arrays;
/*

You are given the array nums consisting of n positive integers. You computed the sum of all non-empty continuous subarrays from the array and then sorted them in non-decreasing order, creating a new array of n * (n + 1) / 2 numbers.
Return the sum of the numbers from index left to index right (indexed from 1), inclusive, in the new array. Since the answer can be a huge number return it modulo 109 + 7.
Example 1:
Input: nums = [1,2,3,4], n = 4, left = 1, right = 5
Output: 13 
Explanation: All subarray sums are 1, 3, 6, 10, 2, 5, 9, 3, 7, 4. After sorting them in non-decreasing order we have the new array [1, 2, 3, 3, 4, 5, 6, 7, 9, 10]. The sum of the numbers from index le = 1 to ri = 5 is 1 + 2 + 3 + 3 + 4 = 13. 
Example 2:
Input: nums = [1,2,3,4], n = 4, left = 3, right = 4
Output: 6
Explanation: The given array is the same as example 1. We have the new array [1, 2, 3, 3, 4, 5, 6, 7, 9, 10]. The sum of the numbers from index le = 3 to ri = 4 is 3 + 3 = 6.
Example 3:
Input: nums = [1,2,3,4], n = 4, left = 1, right = 10
Output: 50
*/
 
public class RangeSumOfSortedSubarraySums {

	// TC --> O(N^2)
	public static int rangeSum(int[] nums, int n, int left, int right) {

		int size = ((nums.length) * (nums.length + 1)) / 2;
		int sum[] = new int[size];
		int pf[] = buildPrefixSum(nums);
		int k = 0;
		for (int i = 0; i < nums.length; i++) {

			for (int j = i; j < nums.length; j++) {
				int subSum = 0;
				if (i == 0) {
					subSum = pf[j];

				} else {
					subSum = pf[j] - pf[i - 1];
				}
				sum[k++] = subSum;
			}

		}
		Arrays.sort(sum);
		// for(int i=0;i<sum.length;i++) {
		// System.out.println(sum[i]);
		// }
		int result = 0;

		for (int i = left - 1; i < right; i++) {
			result = result + sum[i];
		}

		System.out.print(result);
		return result;
	}

	public static int[] buildPrefixSum(int arr[]) {
		int pf[] = new int[arr.length];
		pf[0] = arr[0];
		for (int i = 1; i < arr.length; i++) {
			pf[i] = pf[i - 1] + arr[i];
		}
		return pf;
	}

	public static void main(String[] args) {

		int[] nums = { 1, 2, 3, 4 };
		int left = 1, right = 5, n = 4;
		rangeSum(nums, n, left, right);

	}

}
