
public class p34 {

    public static void main(String[] args) {

        String[] arr = {"flowers", "flow", "fly", "flight"};

        String prefix = "";

        for (int i = 0; i < arr[0].length(); i++) {

            char ch = arr[0].charAt(i);

            for (int j = 1; j < arr.length; j++) {

                if (i >= arr[j].length() || arr[j].charAt(i) != ch) {
                    System.out.println("Prefix: " + prefix);
                    return;
                }
            }

            prefix = prefix + ch;
        }

        System.out.println("Prefix: " + prefix);
    }
}
