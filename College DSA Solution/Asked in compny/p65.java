public class p65 {
    public static void main(String[] args) {

        String str = "abcabcbb";

        int maxLength = 0;

        for (int i = 0; i < str.length(); i++) {

            boolean[] seen = new boolean[65536];

            int count = 0;

            for (int j = i; j < str.length(); j++) {

                char ch = str.charAt(j);

                if (seen[ch]) {
                    break;
                }

                seen[ch] = true;

                count++;

                if (count > maxLength) {
                    maxLength = count;
                }
            }
        }

        System.out.println(maxLength);
    }
}