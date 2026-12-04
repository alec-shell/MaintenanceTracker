/**
 * 12/04/2026   Class created
 */

package com.ars.vmt.DTO.RepositoryDTO;

public class LoginDTO {

    private long userId;
    private String password;

    public LoginDTO(long userId, String password) {
        this.userId = userId;
        this.password = password;
    }

    public LoginDTO() {
        this.userId = 0;
        this.password = null;
    }

    public long getUserId() {
        return userId;
    }

    public String getPassword() {
        return password;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
