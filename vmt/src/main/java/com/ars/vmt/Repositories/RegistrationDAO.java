/**
 * 11/30/2026 Class created.
 */

package com.ars.vmt.Repositories;


import org.slf4j.LoggerFactory;

import org.slf4j.Logger;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class RegistrationDAO {

    // DB fields
    private static final String EMAIL = "email";

    // class/instance vars
    private static final Logger logger = LoggerFactory.getLogger(RegistrationDAO.class);
    private final DataSource dataSource;

    public RegistrationDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * Return whether email exists in the database.
     * @param email String
     * @return boolean
     */
    public boolean getEmailExists(String email) throws SQLException {
        logger.debug("RegistrationDAO.getEmailExists: Email = {}", email);

        String sqlQuery = "SELECT * FROM USER_USERS WHERE " + EMAIL + " = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement prepStmt = conn.prepareStatement(sqlQuery)) {
            prepStmt.setString(1, email);

            try (ResultSet rs = prepStmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException  e) {
            logger.error("getEmailExists SQLException for {}", email, e);
            throw e;
        }
    }

}
