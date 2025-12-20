package com.thermostat.service;

import com.thermostat.dao.ScheduleDAO;
import java.sql.Connection;
import java.sql.SQLException;

public class ThermostatService {

    private final ScheduleDAO scheduleDAO = new ScheduleDAO();

    public void applySchedule(Connection conn, int scheduleId) throws SQLException {
        try {
            conn.setAutoCommit(false);

            scheduleDAO.deactivateOldSchedules(conn);
            scheduleDAO.activateSchedule(conn, scheduleId);

            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }
}
