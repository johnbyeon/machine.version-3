package Enum;

import Entity.User;

public class SystemUser {
    public enum TypeEnum
    {
        ADMIN,
        CUSTOMER,
        UNKNOWN,
        UNINIT;
    }

    public static void setUser(User user) {
        SystemUser.user = user;
    }

    private static User user;
    private static SystemUser.TypeEnum typeEnum;
    private static String userID;

    public static User getUser() {
        return user;
    }





    public static SystemUser.TypeEnum getUserEnum() {
        return typeEnum;
    }

    public static void setUserEnum(SystemUser.TypeEnum typeEnum) {
        SystemUser.typeEnum = typeEnum;
    }


    public static String getUserID() {
        return userID;
    }

    public static void setUserID(String userID) {
        userID = userID;
    }


}
