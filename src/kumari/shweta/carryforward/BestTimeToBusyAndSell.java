/**
 * @author Shweta Kumari
 *2026-11-18
 */
package kumari.shweta.carryforward;



/*Say you have an array, A, for which the ith element is the price of a given stock on day i.
If you were only permitted to complete at most one transaction (ie, buy one and sell one share of the stock), design an algorithm to find the maximum profit.

Return the maximum possible profit.
Problem Constraints
0 <= A.size() <= 700000
1 <= A[i] <= 10^7
Input Format The first and the only argument is an array of integers, A.
Output Format Return an integer, representing the maximum possible profit.
Example Input
Input 1: A = [1, 2] Expected Output - 1
Input 2: A = [1, 4, 5, 2, 4] Expected Output - 4
*/
public class BestTimeToBusyAndSell {

	// TC ->O(N) SC->O(1)
	public static void maxProfit(int[] stockPrice) {

		int N = stockPrice.length;

		if (N < 2) {
			System.out.println("No profitable transaction possible");
			return;
		}
		int maxProfit = 0;
		int maxStockPriceDay = N - 1;
		int buyDay = -1;
		int sellDay = -1;
		int maxStockPrice = stockPrice[N - 1];

		for (int i = N - 2; i >= 0; i--) {
			int profit = maxStockPrice - stockPrice[i];
			if (profit > maxProfit) {
				maxProfit = profit;
				buyDay = i;
				sellDay = maxStockPriceDay;
			}

			if (stockPrice[i] > maxStockPrice) {
				maxStockPrice = stockPrice[i];
				maxStockPriceDay = i;
			}
		}

		System.out.println("Max profit when we buy at " + buyDay + "and selll at " + sellDay + " is ..." + maxProfit);
	}

	public static void main(String[] args) {

		int stockPrice[] = { 1, 4, 5, 2, 4 };
		maxProfit(stockPrice);
	}

}
