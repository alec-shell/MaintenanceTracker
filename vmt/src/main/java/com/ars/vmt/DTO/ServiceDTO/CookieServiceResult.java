/**
 * 11/30/2026 Class created
 */

package com.ars.vmt.DTO.ServiceDTO;

public class CookieServiceResult {

    private String message;
    private Long userId;
    private boolean isValid;


    public CookieServiceResult(String message, Long userId, boolean timedOut) {
        this.message = message;
        this.userId = userId;
        this.isValid = timedOut;
    }

    public CookieServiceResult() {
        this.message = null;
        this.userId = null;
        this.isValid = false;
    }

    public String getMessage() {
        return message;
    }

    public Long getUserId() {
        return userId;
    }

    public boolean getIsValid() {
        return isValid;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setIsValid(boolean valid) {
        this.isValid = valid;
    }

}
