package com.pms.property;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.pms.util.Database;

class PropertyDao {

	List<Property> findByType(String type) throws SQLException {
		String sql = "SELECT id, type, size, city, near, price FROM sell WHERE type = ? ORDER BY price";
		List<Property> properties = new ArrayList<>();
		try (Connection con = Database.getConnection();
				PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, type);
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					properties.add(new Property(rs.getInt("id"), rs.getString("type"),
							rs.getString("size"), rs.getString("city"),
							rs.getString("near"), rs.getBigDecimal("price")));
				}
			}
		}
		return properties;
	}
}
