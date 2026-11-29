/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.DTO.ControllerDTO;

public class AccountCreationDTO {

    private String email;
    private String password;
    private String firstNm;
    private String lastNm;

    public AccountCreationDTO(String email, String password, String firstNm, String lastNm) {
        this.email = email;
        this.password = password;
        this.firstNm = firstNm;
        this.lastNm = lastNm;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setFirstNm(String firstNm) {
        this.firstNm = firstNm;
    }

    public void setLastNm(String lastNm) {
        this.lastNm = lastNm;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }

    public String getFirstNm() {
        return this.firstNm;
    }

    public String getLastNm() {
        return lastNm;
    }

}
