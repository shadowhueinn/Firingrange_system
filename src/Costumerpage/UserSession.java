package Costumerpage;

public class UserSession {
    public static int userId ; 
    public static String email = "";
    public static String password = "";
    public static String phone = ""; 

    public static void setUserInfo(int id, String userEmail, String userPass, String userPhone) {
        userId = id;
        email = userEmail;
        password = userPass;
        phone = userPhone;
    }

    public static void clearSession() {
        userId = 0;
        email = "";
        password = "";
        phone = "";
    }
}