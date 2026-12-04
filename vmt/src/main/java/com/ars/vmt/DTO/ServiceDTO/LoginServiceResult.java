package com.ars.vmt.DTO.ServiceDTO;

import org.springframework.http.ResponseCookie;

public class LoginServiceResult {

    private String message;
    private ResponseCookie cookie;
    private boolean loginSuccessful;

    public LoginServiceResult(String message, ResponseCookie cookie, boolean loginSuccessful) {
        this.message = message;
        this.cookie = cookie;
        this.loginSuccessful = loginSuccessful;
    }

    public LoginServiceResult() {
        this.message = null;
        this.cookie = null;
        this.loginSuccessful = false;
    }

    public String getMessage() {
        return message;
    }

    public ResponseCookie getCookie() {
        return cookie;
    }

    public boolean getLoginSuccessful() {
        return loginSuccessful;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCookie(ResponseCookie cookie) {
        this.cookie = cookie;
    }

    public void setLoginSuccessful(boolean loginSuccessful) {
        this.loginSuccessful = loginSuccessful;
    }

}
