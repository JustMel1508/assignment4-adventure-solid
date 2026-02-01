package org.example.repository.impl;

import org.example.exception.DatabaseOperationException;
import org.example.model.*;
import org.example.repository.interfaces.ICrudRepository;
import org.example.utils.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CharacterRepository implements ICrudRepository<CharacterBase> {
    @Override
    public CharacterBase create(CharacterBase ch) {
        String sql = "INSERT INTO characters (name, power_level, type, world_id) VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, ch.getName());
            ps.setInt(2, ch.getPowerLevel());
            ps.setString(3, ch.getType());
            ps.setInt(4, ch.getWorldId());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                if (ch instanceof Hero) return new Hero(id, ch.getName(), ch.getPowerLevel(), ch.getWorldId());
                return new Villain(id, ch.getName(), ch.getPowerLevel(), ch.getWorldId());
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error creating character", e);
        }
        return null;
    }

    @Override
    public List<CharacterBase> getAll() {
        List<CharacterBase> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             ResultSet rs = c.createStatement().executeQuery("SELECT * FROM characters")) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int power = rs.getInt("power_level");
                int wId = rs.getInt("world_id");
                String type = rs.getString("type");

                if ("HERO".equals(type)) list.add(new Hero(id, name, power, wId));
                else list.add(new Villain(id, name, power, wId));
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error getting characters", e);
        }
        return list;
    }
}