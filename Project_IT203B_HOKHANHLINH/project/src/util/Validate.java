package util;

public class Validate {

    public static boolean isEmail(String email) {
        return email.contains("@");
    }

    public static boolean isPhone(String phone) {
        return phone.matches("\\d{10}");
    }
}