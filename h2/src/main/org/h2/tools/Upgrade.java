package org.h2.tools;

import java.sql.SQLException;
import java.util.Properties;
import org.h2.jdbc.JdbcConnection;

public final class Upgrade {
    private Upgrade() {}

    public static boolean upgrade(String url, Properties info, int version) throws Exception {
        try (JdbcConnection conn = new JdbcConnection(url, info, null, null, false)) {
            // In full upstream, scripts may be executed here. Not required for compile.
            return true;
        } catch (SQLException e) {
            throw e;
        }
    }
}
