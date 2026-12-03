package com.example.myapplication.Databases;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashMap;

public class SessionManager {

    SharedPreferences usersSession;
    SharedPreferences.Editor editor;
    Context con;

    public static final String SESSION_USERSESSION = "userSession";
    public static final String SESSION_REMEMBERME = "rememberMe";
    public static final String SESSION_REMEMBERME2 = "rememberMe";
    public static final String SESSION_USERSESSIONN= "userSession";

    private static final String IS_LOGIN = "IsLoggedIn";

    public static final String KEY_PHONENUMBER = "phoneNumber";
    public static final String KEY_EMAIl = "email";
    public static final String KEY_PASSWORD = "password";
    public static final String KEY_HOW = "How many?";

    private static final String IS_REMEMBERME = "IsRememberMe";

    public static final String KEY_SESSIONPHONENUMBER = "phoneNumber";
    public static final String KEY_SESSIONPASSWORD = "password";
    public static final String KEY_SESSIONHOW = "How many?";






    public SessionManager(Context _context, String sessionName ) {
        con = _context;
        usersSession = con.getSharedPreferences(sessionName, Context.MODE_PRIVATE);
        editor = usersSession.edit();


    }



    public void createLoginSession(String phoneNumber, String email, String password) {

        editor.putBoolean(IS_LOGIN, true);

        editor.putString(KEY_PHONENUMBER, phoneNumber);
        editor.putString(KEY_EMAIl, email);
        editor.putString(KEY_PASSWORD, password);

        editor.commit();

    }

    public HashMap<String, String> getUserDetailFromSession() {
        HashMap<String, String> userData = new HashMap<String, String>();

        userData.put(KEY_PHONENUMBER, usersSession.getString(KEY_PHONENUMBER, null));
        userData.put(KEY_EMAIl, usersSession.getString(KEY_EMAIl, null));
        userData.put(KEY_PASSWORD, usersSession.getString(KEY_PASSWORD, null));

        return userData;
    }
    public HashMap<String, String> getUserDetailFromSession2() {
        HashMap<String, String> userData = new HashMap<String, String>();
        userData.put(KEY_HOW, usersSession.getString(KEY_HOW, null));
        return userData;
    }

    public boolean checkLogin() {

        if (usersSession.getBoolean(IS_LOGIN, false)) {
            return true;
        } else
            return false;
    }

    public void logoutUserFromSession() {
        editor.clear();
        editor.commit();
    }

    public void createRememberMe(String phoneNumber, String password) {

        editor.putBoolean(IS_REMEMBERME, true);
        editor.putString(KEY_SESSIONPHONENUMBER, phoneNumber);
        editor.putString(KEY_SESSIONPASSWORD, password);

        editor.commit();

    }
    public void createRememberMe2(String Cal) {
        editor.putBoolean(IS_REMEMBERME, true);
        editor.putString(KEY_SESSIONHOW, Cal);
        editor.commit();

    }

    public HashMap<String, String> getRememberMeDetailsFromSession() {
        HashMap<String, String> userData = new HashMap<String, String>();

        userData.put(KEY_SESSIONPHONENUMBER, usersSession.getString(KEY_SESSIONPHONENUMBER, null));
        userData.put(KEY_SESSIONPASSWORD, usersSession.getString(KEY_SESSIONPASSWORD, null));

        return userData;
    }
    public HashMap<String, String> getRememberMeDetailsFromSession2() {
        HashMap<String, String> userData = new HashMap<String, String>();

        userData.put(KEY_SESSIONHOW, usersSession.getString(KEY_SESSIONHOW, null));


        return userData;
    }

    public boolean checkRememberMe() {

        if (usersSession.getBoolean(IS_REMEMBERME, false)) {
            return true;
        } else
            return false;
    }





}
