public class p7 {
    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        // Step 1: Check length
        if (s1.length() != s2.length()) {
            System.out.println("Strings are NOT Simqual");
            return;
        }

        // Step 2: Create frequency array
        int[] freq = new int[26];

        // Step 3: Increase frequency for first string
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            freq[ch - 'a']++;
        }

        // Step 4: Decrease frequency for second string
        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);
            freq[ch - 'a']--;
        }

        // Step 5: Check all frequencies
        boolean isSimqual = true;

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                isSimqual = false;
                break;
            }
        }

        // Step 6: Print result
        if (isSimqual) {
            System.out.println("Strings are Simqual");
        } else {
            System.out.println("Strings are NOT Simqual");
        }
    }
}