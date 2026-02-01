package org.example.repository.impl;

import org.example.exception.DatabaseOperationException;
import org.example.model.Quest;
import org.example.repository.interfaces.ICrudRepository;
import org.example.utils.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestRepository implements ICrudRepository<Quest> {
    @Override
    public Quest create(Quest q) {
        String sql = "INSERT INTO quests (title, required_power, access_type, world_id) VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, q.getTitle());
            ps.setInt(2, q.getRequiredPower());
            ps.setString(3, "ANY");
            ps.setInt(4, q.getWorld().getId());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Quest(rs.getInt("id"), q.getTitle(), q.getRequiredPower(), q.getWorld());
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error creating quest", e);
        }
        return null;
    }

    @Override
    public List<Quest> getAll() {
        return new ArrayList<>();
    }
}