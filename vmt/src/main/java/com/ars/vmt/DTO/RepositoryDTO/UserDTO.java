/**
 * 11/23/2026   Class created
 */

package com.ars.vmt.DTO.RepositoryDTO;

import java.sql.Date;

public class UserDTO {
    private long userId;
    private String firstName;
    private String lastName;
    private String email;
    private Date joinDt;

    public UserDTO(long userId, String firstName, String lastName, String email, Date joinDt) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.joinDt = joinDt;
    }

    public UserDTO() {
        userId = -1;
        firstName = null;
        lastName = null;
        email = null;
        joinDt = null;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setJoinDt(Date joinDt) {
        this.joinDt = joinDt;
    }

    public long getUserId() {
        return userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public Date getJoinDt() {
        return joinDt;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("User ID: "); sb.append(this.userId);
        sb.append("\nFirst Name: "); sb.append(this.firstName);
        sb.append("\nLast Name: "); sb.append(this.lastName);
        sb.append("\nEmail: "); sb.append(this.email);
        sb.append("\nJoin Date: "); sb.append(this.joinDt);

        return sb.toString();
    }

}
