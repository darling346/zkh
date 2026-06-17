package com.fk.reim.common.security;

public class UserContext {

    private static final ThreadLocal<String> USER_ID = new ThreadLocal<>();
    private static final ThreadLocal<String> EMP_NO = new ThreadLocal<>();
    private static final ThreadLocal<String> USER_NAME = new ThreadLocal<>();
    private static final ThreadLocal<String> ROLE = new ThreadLocal<>();

    public static void setUserId(String userId) { USER_ID.set(userId); }
    public static String getUserId() { return USER_ID.get(); }

    public static void setEmpNo(String empNo) { EMP_NO.set(empNo); }
    public static String getEmpNo() { return EMP_NO.get(); }

    public static void setUserName(String userName) { USER_NAME.set(userName); }
    public static String getUserName() { return USER_NAME.get(); }

    public static void setRole(String role) { ROLE.set(role); }
    public static String getRole() { return ROLE.get(); }

    public static void clear() {
        USER_ID.remove();
        EMP_NO.remove();
        USER_NAME.remove();
        ROLE.remove();
    }
}
