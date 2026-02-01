package org.example.repository.impl;
import org.example.exception.DatabaseOperationException;
import org.example.model.World;
import org.example.repository.interfaces.ICrudRepository;
import org.example.utils.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class WorldRepository implements ICrudRepository<World> {
    @Override
    public World create(World w) {
        String sql = "INSERT INTO worlds (name, universe_type) VALUES (?, ?) RETURNING id";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, w.getName());
            ps.setString(2, w.getUniverseType());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new World(rs.getInt("id"), w.getName(), w.getUniverseType());
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error creating world", e);
        }
        return null;
    }
    @Override
    public List<World> getAll() {
        List<World> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             ResultSet rs = c.createStatement().executeQuery("SELECT * FROM worlds")) {
            while (rs.next()) {
                list.add(new World(rs.getInt("id"), rs.getString("name"), rs.getString("universe_type")));
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error getting worlds", e);
        }
        return list;
    }
}