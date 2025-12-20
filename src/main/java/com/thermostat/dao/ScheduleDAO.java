package com.thermostat.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ScheduleDAO {

    public void deactivateOldSchedules(Connection conn) throws SQLException {
        String sql = "UPDATE schedules SET active = false";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.executeUpdate();
        }
    }

    public void activateSchedule(Connection conn, int scheduleId) throws SQLException {
        String sql = "UPDATE schedules SET active = true WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, scheduleId);
            ps.executeUpdate();
        }
    }
}
