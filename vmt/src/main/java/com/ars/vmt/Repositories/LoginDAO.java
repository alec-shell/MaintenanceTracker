/**
 * 12/04/2026   Class created
 */

package com.ars.vmt.Repositories;

import com.ars.vmt.DTO.RepositoryDTO.LoginDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class LoginDAO {

    private static final String USER_ID = "USER_ID";
    private static final String PASSWORD = "USER_PASSWORD";

    private static final Logger logger = LoggerFactory.getLogger(LoginDAO.class);
    private final DataSource dataSource;

    public LoginDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public LoginDTO getUserByEmail(String email) throws SQLException {
        logger.debug("LoginDAO.getUserByEmail");

        String sqlQuery = "SELECT * FROM USER_USERS WHERE USER_EMAIL = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement prepStmt = conn.prepareStatement(sqlQuery)) {
            prepStmt.setString(1, email);

            try (ResultSet rs = prepStmt.executeQuery()) {
                LoginDTO loginDTO = new LoginDTO();

                if (rs.next()) {
                    loginDTO.setUserId(rs.getLong(USER_ID));
                    loginDTO.setPassword((rs.getString(PASSWORD)));
                }

                return loginDTO;
            }

        } catch (SQLException e) {
            logger.error("LoginDAO.getUserByEmail SQLException", e);
            throw e;
        }
    }

}
