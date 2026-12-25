package com.pms.admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.pms.util.Database;
import com.pms.util.Passwords;

class AdminDao {

	/** Returns the admin when the credentials are correct, otherwise null. */
	Admin authenticate(String name, String password) throws SQLException {
		String sql = "SELECT id, name, email, nic, phone, password_hash FROM admin WHERE name = ?";
		try (Connection con = Database.getConnection();
				PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setString(1, name);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next() && Passwords.matches(password, rs.getString("password_hash"))) {
					return map(rs);
				}
				return null;
			}
		}
	}

	Admin findById(int id) throws SQLException {
		String sql = "SELECT id, name, email, nic, phone FROM admin WHERE id = ?";
		try (Connection con = Database.getConnection();
				PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setInt(1, id);
			try (ResultSet rs = stmt.executeQuery()) {
				return rs.next() ? map(rs) : null;
			}
		}
	}

	void insert(AdminForm form) throws SQLException {
		String sql = "INSERT INTO admin (name, email, nic, phone, password_hash) VALUES (?, ?, ?, ?, ?)";
		try (Connection con = Database.getConnection();
				PreparedStatement stmt = con.prepareStatement(sql)) {
			bindDetails(stmt, form);
			stmt.setString(5, Passwords.hash(form.password));
			stmt.executeUpdate();
		}
	}

	/** Updates the details; a blank password keeps the current one. */
	void update(int id, AdminForm form) throws SQLException {
		boolean newPassword = !form.password.isEmpty();
		String sql = "UPDATE admin SET name = ?, email = ?, nic = ?, phone = ?"
				+ (newPassword ? ", password_hash = ?" : "") + " WHERE id = ?";
		try (Connection con = Database.getConnection();
				PreparedStatement stmt = con.prepareStatement(sql)) {
			bindDetails(stmt, form);
			int next = 5;
			if (newPassword) {
				stmt.setString(next++, Passwords.hash(form.password));
			}
			stmt.setInt(next, id);
			stmt.executeUpdate();
		}
	}

	void delete(int id) throws SQLException {
		try (Connection con = Database.getConnection();
				PreparedStatement stmt = con.prepareStatement("DELETE FROM admin WHERE id = ?")) {
			stmt.setInt(1, id);
			stmt.executeUpdate();
		}
	}

	private static void bindDetails(PreparedStatement stmt, AdminForm form) throws SQLException {
		stmt.setString(1, form.name);
		stmt.setString(2, form.email);
		stmt.setString(3, form.nic);
		stmt.setString(4, form.phone);
	}

	private static Admin map(ResultSet rs) throws SQLException {
		return new Admin(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
				rs.getString("nic"), rs.getString("phone"));
	}
}
