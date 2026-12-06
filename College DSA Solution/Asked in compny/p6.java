
public class p6{

    public static void main(String[] args) {

        String str = "ABA";

        int n = str.length();

        System.out.println("Harmonious Substrings:");

        // Step 1: Select starting position
        for (int i = 0; i < n; i++) {

            // Store frequency of characters
            int[] freq = new int[26];

            // Step 2: Select ending position
            for (int j = i; j < n; j++) {

                // Count current character
                char ch = str.charAt(j);

                freq[ch - 'A']++;

                int max = 0;
                int min = Integer.MAX_VALUE;

                // Step 3: Find maximum and minimum frequency
                for (int k = 0; k < 26; k++) {

                    if (freq[k] > 0) {

                        if (freq[k] > max) {
                            max = freq[k];
                        }

                        if (freq[k] < min) {
                            min = freq[k];
                        }
                    }
                }

                // Step 4: Check harmonious condition
                if (max - min <= 1) {

                    System.out.print(str.substring(i, j + 1) + " ");
                }
            }
        }
    }
}
