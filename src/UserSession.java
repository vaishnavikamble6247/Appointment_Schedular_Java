public class UserSession {
    private static String email;
    private static String emailPassword;
    private static String username;

    public static void setEmail(String email) {
        UserSession.email = email;
    }

    public static String getEmail() {
        return email;
    }

    public static void setEmailPassword(String password) {
        UserSession.emailPassword = password;
    }

    public static String getEmailPassword() {
        return emailPassword;
    }

    public static void setUsername(String name) {
        UserSession.username = name;
    }

    public static String getUsername() {
        return username;
    }

    public static void clearSession() {
        email = null;
        emailPassword = null;
        username = null;
    }

    public static void setUser(String username, String email, String phone, String emailPass) {
    }

    public static void setPhone(String phone) {
    }
}
