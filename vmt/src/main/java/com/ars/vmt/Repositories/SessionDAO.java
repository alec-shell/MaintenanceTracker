/**
 * 11/27/2026 Class created.
 */

package com.ars.vmt.Repositories;

import com.ars.vmt.DTO.RepositoryDTO.SessionDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;

@Repository
public class SessionDAO {

    //DB fields
    private static final String SES_ID = "SES_ID";
    private static final String USER_ID = "SES_USER_ID";
    private static final String ISSUE_TS = "SES_ISSUE_TS";
    private static final String LAST_ACT_TS = "SES_LAST_ACT_TS";
    private static final String EXP_TS = "SES_EXP_TS";

    // class/instance vars
    private static final Logger logger = LoggerFactory.getLogger(SessionDAO.class);
    private final DataSource dataSource;

    public SessionDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * Insert a new session to the database.
     * @param sesDto SessionDTO
     * @return number of rows affected: int
     * @throws SQLException
     */
    public int insertSession(SessionDTO sesDto) throws SQLException {
        logger.debug("SessionDAO.insertSession");

        String sqlQuery = """
                INSERT INTO SES_SESSION (
                SES_ID, SES_USER_ID, SES_ISSUE_TS, SES_LAST_ACT_TS, SES_EXP_TS)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement prepStmt = conn.prepareStatement(sqlQuery)) {
            prepStmt.setString(1, sesDto.getSessionId());
            prepStmt.setLong(2, sesDto.getUserId());
            prepStmt.setTimestamp(3, Timestamp.from(sesDto.getIssuedTs()));
            prepStmt.setTimestamp(4, Timestamp.from(sesDto.getLastActTs()));
            prepStmt.setTimestamp(5, Timestamp.from(sesDto.getExpTs()));

            return prepStmt.executeUpdate();

        } catch (SQLException e) {
            logger.error("insertSession SQLException for {}", sesDto, e);
            throw e;
        }
    }

    /**
     * Get a SessionDTO object by sesId
     * @param sesId String
     * @return SessionDTO or NULL
     * @throws SQLException
     */
    public SessionDTO getSesDtoBySesId(String sesId) throws SQLException {
        logger.debug("SessionDTO.getSesDtoBySesId");

        String sqlQuery = "SELECT * FROM SES_SESSION WHERE " + SES_ID + " = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement prepStmt = conn.prepareStatement(sqlQuery)) {
            prepStmt.setString(1, sesId);

            try (ResultSet rs = prepStmt.executeQuery()) {

                if (rs.next()) {

                    return buildSesDto(rs);
                }

                return null;
            }
        } catch (SQLException e) {
            logger.error("getSesDtoBySesId SQLException for ID {}", sesId, e);
            throw e;
        }
    }

    /**
     * Get an ArrayList of SessionDTO objects from the DB by userId
     * @param userId long
     * @return ArrayList<SessionDTO>
     * @throws SQLException
     */
    public ArrayList<SessionDTO> getSesDtosByUserId(long userId) throws SQLException {
        logger.debug("SessionDTO.getSesDtoByUserId: ID = {}", userId);

        String sqlQuery = "SELECT * FROM SES_SESSION WHERE " + USER_ID + " = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement prepStmt = conn.prepareStatement(sqlQuery)) {
            prepStmt.setLong(1, userId);

            try (ResultSet rs = prepStmt.executeQuery()) {
                ArrayList<SessionDTO> sesDtos = new ArrayList<>();

                while (rs.next()) {
                    sesDtos.add(buildSesDto(rs));
                }

                return sesDtos;
            }
        } catch (SQLException e) {
            logger.error("getSesDtosByUserId SQLEXCEPTION for ID {}", userId, e);
            throw e;
        }
    }

    /**
     * Update the SES_LAST_ACT_TS for sesDto.sessionId;
     * @param sesDto SessionDTO
     * @return boolean
     * @throws SQLException
     */
    public boolean updateLastActTs(SessionDTO sesDto) throws SQLException {
        logger.debug("SessionDTO.updateLastActTs");

        String sqlQuery = "UPDATE SES_SESSION SET " + LAST_ACT_TS + " = ? WHERE " + SES_ID + " = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement prepStmt = conn.prepareStatement(sqlQuery)) {
            prepStmt.setTimestamp(1, Timestamp.from(sesDto.getLastActTs()));
            prepStmt.setString(2, sesDto.getSessionId());

            return prepStmt.executeUpdate() == 1;
        } catch (SQLException e) {
            logger.error("updateLastActTs SQLException for ID {}", sesDto.getSessionId(), e);
            throw e;
        }
    }

    /**
     * Helper method for building SessionDTO objects
     * @param rs : ResultSet
     * @return SessionDTO
     * @throws SQLException
     */
    private SessionDTO buildSesDto(ResultSet rs) throws SQLException {
        SessionDTO sesDto = new SessionDTO();

        sesDto.setSessionId(rs.getString(SES_ID));
        sesDto.setUserId(rs.getLong(USER_ID));
        sesDto.setIssuedTs(rs.getTimestamp(ISSUE_TS).toInstant());
        sesDto.setLastActTs(rs.getTimestamp(LAST_ACT_TS).toInstant());
        sesDto.setExpTs(rs.getTimestamp(EXP_TS).toInstant());

        return sesDto;
    }

}
