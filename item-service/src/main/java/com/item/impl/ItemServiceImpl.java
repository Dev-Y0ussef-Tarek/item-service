package com.item.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.item.model.Item;
import com.item.service.ItemService;

public class ItemServiceImpl implements ItemService {

    private DataSource dataSource;

    public ItemServiceImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public boolean addItem(Item item) {
        String sql = "INSERT INTO item (name, price, total_number) VALUES (?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrice());
            ps.setInt(3, item.getTotalNumber());

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Item add error -> " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateItem(Item item) {
        String sql = "UPDATE item SET name = ?, price = ?, total_number = ? WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrice());
            ps.setInt(3, item.getTotalNumber());
            ps.setLong(4, item.getId());

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Item update error -> " + e.getMessage());
            return false;
        }
    }

    @Override
    public Item getItemById(Long id) {
        String sql = "SELECT id, name, price, total_number FROM item WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Item item = new Item();
                    item.setId(rs.getLong("id"));
                    item.setName(rs.getString("name"));
                    item.setPrice(rs.getDouble("price"));
                    item.setTotalNumber(rs.getInt("total_number"));
                    return item;
                }
            }
        } catch (SQLException e) {
            System.out.println("Get item by id error -> " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Item> getAllItems() {
        String sql = "SELECT id, name, price, total_number FROM item ORDER BY id";
        List<Item> items = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Item it = new Item();
                it.setId(rs.getLong("id"));
                it.setName(rs.getString("name"));
                it.setPrice(rs.getDouble("price"));
                it.setTotalNumber(rs.getInt("total_number"));
                items.add(it);
            }
        } catch (SQLException e) {
            System.out.println("Get all items error -> " + e.getMessage());
        }
        return items;
    }

    @Override
    public boolean deleteItemById(Long id) {
        String sql = "DELETE FROM item WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Delete item error -> " + e.getMessage());
            return false;
        }
    }
}
