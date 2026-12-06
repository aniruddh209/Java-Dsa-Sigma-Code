
public class p5 {

    public static void main(String[] args) {

        // Step 1: Input
        String secret = "cat";

        String[] sentences = {
            "I love my pet",
            "A car ran fast",
            "He bought a hat",
            "The cat sat on the mat"
        };

        int n = sentences.length;

        // Step 2: Create an array to store scores
        int[] scores = new int[n];

        // Step 3: Calculate similarity score
        for (int i = 0; i < n; i++) {

            int score = 0;

            // Divide sentence into words
            String[] words = sentences[i].split("\\s+");

            // Check every word
            for (int j = 0; j < words.length; j++) {

                // Check whether word length is equal
                if (words[j].length() == secret.length()) {

                    // Compare characters
                    for (int k = 0; k < secret.length(); k++) {

                        char ch1 = Character.toLowerCase(words[j].charAt(k));

                        char ch2 = Character.toLowerCase(secret.charAt(k));

                        if (ch1 == ch2) {
                            score++;
                        }
                    }
                }
            }

            scores[i] = score;
        }

        // Step 4: Sort sentences by score (descending order)
        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - 1 - i; j++) {

                if (scores[j] < scores[j + 1]) {

                    // Swap scores
                    int tempScore = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = tempScore;

                    // Swap sentences
                    String tempSentence = sentences[j];
                    sentences[j] = sentences[j + 1];
                    sentences[j + 1] = tempSentence;
                }
            }
        }

        // Step 5: Print final decoded string
        System.out.println("Final Decoded String:");

        for (int i = 0; i < n; i++) {
            System.out.print(sentences[i] + " ");
        }
    }
}
