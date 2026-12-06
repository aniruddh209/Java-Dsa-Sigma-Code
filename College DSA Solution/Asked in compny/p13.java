
public class p13 {

    public static void main(String[] args) {

        int[] prices = {7, 1, 5, 3, 6, 4};

        int profit = 0;

        for (int i = 0; i < prices.length - 1; i++) {

            if (prices[i + 1] > prices[i]) {

                profit = profit + (prices[i + 1] - prices[i]);

            }
        }

        System.out.println("Maximum Profit: " + profit);
    }
}
