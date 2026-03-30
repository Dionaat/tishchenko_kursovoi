package dao;

import domain.Tiker;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TikerDAO {

    private Connection getConnection() throws SQLException {
        return new DbConnectionBuilder().getConnection();
    }

    public List<Tiker> findAll() {
        List<Tiker> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM tiker");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Tiker(
                        rs.getInt("id"),
                        rs.getString("name_tiker"),
                        rs.getString("deal_place")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Tiker findById(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM tiker WHERE id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Tiker(
                        rs.getInt("id"),
                        rs.getString("name_tiker"),
                        rs.getString("deal_place")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void insert(Tiker t) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO tiker(name_tiker, deal_place) VALUES (?,?)")) {

            ps.setString(1, t.getNameTiker());
            ps.setString(2, t.getDealPlace());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Tiker t) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE tiker SET name_tiker=?, deal_place=? WHERE id=?")) {

            ps.setString(1, t.getNameTiker());
            ps.setString(2, t.getDealPlace());
            ps.setInt(3, t.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM tiker WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}