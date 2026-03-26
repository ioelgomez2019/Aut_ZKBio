package com.ngtest.core.utils;

import com.ngtest.core.config.EnvironmentConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DbUtil {

    private DbUtil() {
    }

    public static Connection connectFromConfig() {
        String url = EnvironmentConfig.get("db.url");
        String username = EnvironmentConfig.get("db.username");
        String password = EnvironmentConfig.get("db.password");
        return connect(url, username, password);
    }

    public static Connection connect(String url, String username, String password) {
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException exception) {
            throw new IllegalStateException("No se pudo abrir conexion SQL Server", exception);
        }
    }

    public static List<Map<String, Object>> query(Connection connection, String sql) {
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            return toRows(resultSet);
        } catch (SQLException exception) {
            throw new IllegalStateException("No se pudo ejecutar query SQL", exception);
        }
    }

    private static List<Map<String, Object>> toRows(ResultSet resultSet) throws SQLException {
        List<Map<String, Object>> rows = new ArrayList<>();
        ResultSetMetaData metadata = resultSet.getMetaData();

        while (resultSet.next()) {
            Map<String, Object> row = new HashMap<>();
            for (int index = 1; index <= metadata.getColumnCount(); index++) {
                row.put(metadata.getColumnLabel(index), resultSet.getObject(index));
            }
            rows.add(row);
        }
        return rows;
    }
}
