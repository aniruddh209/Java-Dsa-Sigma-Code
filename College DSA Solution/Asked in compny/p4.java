
public class p4 {

    public static void main(String[] args) {

        // Step 1: Input
        int N = 4;
        int K = 2;

        String[] items = {
            "500:Electronics",
            "400:Electronics",
            "300:Electronics",
            "200:Sports",
            "150:Beauty",
            "100:Beauty"
        };

        // Step 2: Create arrays
        int size = items.length;

        int[] prices = new int[size];
        String[] categories = new String[size];

        // Step 3: Separate price and category
        for (int i = 0; i < size; i++) {

            String[] parts = items[i].split(":");

            prices[i] = Integer.parseInt(parts[0]);

            categories[i] = parts[1];
        }

        // Step 4: Sort items by price (highest to lowest)
        for (int i = 0; i < size - 1; i++) {

            for (int j = 0; j < size - 1 - i; j++) {

                if (prices[j] < prices[j + 1]) {

                    // Swap prices
                    int tempPrice = prices[j];

                    prices[j] = prices[j + 1];

                    prices[j + 1] = tempPrice;

                    // Swap categories
                    String tempCategory = categories[j];

                    categories[j] = categories[j + 1];

                    categories[j + 1] = tempCategory;
                }
            }
        }

        // Step 5: Store selected categories and their counts
        String[] selectedCategories = new String[size];

        int[] categoryCounts = new int[size];

        int selectedItems = 0;

        int totalPrice = 0;

        int categorySize = 0;

        // Step 6: Select items
        for (int i = 0; i < size; i++) {

            int index = -1;

            // Search for the category
            for (int j = 0; j < categorySize; j++) {

                if (selectedCategories[j].equals(categories[i])) {

                    index = j;

                    break;
                }
            }

            // If category is new
            if (index == -1) {

                selectedCategories[categorySize] = categories[i];

                categoryCounts[categorySize] = 0;

                index = categorySize;

                categorySize++;
            }

            // Check category limit
            if (categoryCounts[index] < K) {

                totalPrice = totalPrice + prices[i];

                categoryCounts[index]++;

                selectedItems++;

                // Stop after selecting N items
                if (selectedItems == N) {
                    break;
                }
            }
        }

        // Step 7: Print result
        System.out.println("Maximum Price = " + totalPrice);
    }
}
