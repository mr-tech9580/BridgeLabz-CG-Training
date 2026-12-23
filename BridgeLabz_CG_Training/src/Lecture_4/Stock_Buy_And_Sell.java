package Lecture_4;

public class Stock_Buy_And_Sell {

	public static void main(String[] args) {
		
		 int[] prices = {70, 15, 50, 30, 65, 40};

	        int minprice = prices[0];
	        int bestprofit = 0;

	        int buyprice = 0;
	        int sellprice = 0;

	        for (int i = 1; i < prices.length; i++) {

	            int currprofit = prices[i] - minprice;

	            if (currprofit > bestprofit) {
	                bestprofit = currprofit;
	                buyprice = minprice;
	                sellprice = prices[i];
	            }

	            if (prices[i] < minprice) {
	                minprice = prices[i];
	            }
	        }

	        System.out.println("Best Trade Profit:" + bestprofit
	                + " (Buy at Rs " + buyprice
	                + ", Sell at Rs " + sellprice + ")");

	}

}
