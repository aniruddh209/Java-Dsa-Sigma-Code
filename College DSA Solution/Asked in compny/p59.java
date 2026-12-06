public class p59 {
    public static void main(String[] args) {
        String password = "Abc@1234";

        boolean upper = false;
        boolean digit = false;
        boolean special = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                upper = true;
            } else if (ch >= '0' && ch <= '9') {
                digit = true;
            } else if (!((ch >= 'a' && ch <= 'z'))) {
                special = true;
            }
        }

        if (password.length() >= 8 &&
            upper && digit && special) {
            System.out.println("Valid Password");
        } else {
            System.out.println("Invalid Password");
        }
    }
}