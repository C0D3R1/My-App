package com.example.myapplication;

public class UserHelperClass {

    String email, phone, password, confirmpass;

    public UserHelperClass(){
    }

    public UserHelperClass(String email, String phone, String password, String confirmpass) {
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.confirmpass = confirmpass;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumber() {return phone;}

    public void setNumber(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmpass() {
        return confirmpass;
    }

    public void setConfirmpass(String confirmpass) {
        this.confirmpass = confirmpass;
    }
}
