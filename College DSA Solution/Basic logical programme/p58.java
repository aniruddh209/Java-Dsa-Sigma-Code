
public class p58 {

    // Method to check whether two words are anagrams
    static boolean isAnagram(String a, String b) {

        if (a.length() != b.length()) {
            return false;
        }

        int[] freq = new int[26];

        // Count characters in first word
        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);
            freq[ch - 'a']++;
        }

        // Decrease characters from second word
        for (int i = 0; i < b.length(); i++) {
            char ch = b.charAt(i);
            freq[ch - 'a']--;
        }

        // Check whether all frequencies are zero
        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};

        boolean[] visited = new boolean[words.length];

        // Take one word at a time
        for (int i = 0; i < words.length; i++) {

            if (visited[i]) {
                continue;
            }

            System.out.print("[");

            // Print current word
            System.out.print(words[i]);
            visited[i] = true;

            // Compare with remaining words
            for (int j = i + 1; j < words.length; j++) {

                if (!visited[j] && isAnagram(words[i], words[j])) {

                    System.out.print(", " + words[j]);
                    visited[j] = true;
                }
            }

            System.out.println("]");
        }
    }
}
