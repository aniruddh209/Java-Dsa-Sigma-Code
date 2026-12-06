
public class p8 {
    public static void main(String[] args) {

        int amount = 27;
        int[] coins = {1, 2, 5, 10};

        int[] dp = new int[amount + 1];

        // Initially, assume every amount is impossible
        for (int i = 0; i <= amount; i++) {
            dp[i] = amount + 1;
        }

        // Zero amount needs zero coins
        dp[0] = 0;

        // Check every amount
        for (int i = 1; i <= amount; i++) {

            // Try every available coin
            for (int j = 0; j < coins.length; j++) {

                if (coins[j] <= i) {

                    int newCount = dp[i - coins[j]] + 1;

                    if (newCount < dp[i]) {
                        dp[i] = newCount;
                    }
                }
            }
        }

        System.out.println("Minimum coins needed: " + dp[amount]);
    }
}
