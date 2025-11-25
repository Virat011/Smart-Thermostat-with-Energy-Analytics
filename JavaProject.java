import ui.ThermostatDashboard;

public class JavaProject {
    public static void main(String[] args) {
        // --- Added JDBC + File Logging ---
        double temperature = 25.0; // dummy sensor value
        utils.DataLogger.logToFile(temperature);
        utils.DatabaseManager.storeTemperature(temperature);

        ThermostatDashboard.launchDashboard();
    }
}


