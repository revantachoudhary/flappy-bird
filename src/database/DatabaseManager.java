package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DatabaseManager {
	// Step 1: Connect to database

	public static Connection connect() {
		try {
			return DriverManager.getConnection(
					"jdbc:sqlite:flappybird.db");
		} catch (SQLException e) {
			System.out.println(e);
			return null;
		}
	}

	// Step 2: Create table
	public static void createTable() {
		String sql = "CREATE TABLE IF NOT EXISTS attempts ("
				+ "id INTEGER PRIMARY KEY AUTOINCREMENT,"
				+ "score INTEGER,"
				+ "duration REAL,"
				+ "played_at DATETIME DEFAULT CURRENT_TIMESTAMP"
				+ ");";

		try (Connection conn = connect(); Statement stmt = conn.createStatement()) {

			stmt.execute(sql);

		} catch (Exception e) {
		}
	}

	public static void insertScore(int score, double duration) {
		String sql = "INSERT INTO attempts(score, duration, played_at) VALUES(?, ?, ?)";

		try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, score);
			pstmt.setDouble(2, duration);

			String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

			pstmt.setString(3, currentTime);

			pstmt.executeUpdate();

		} catch (Exception e) {
		}
	}
}
