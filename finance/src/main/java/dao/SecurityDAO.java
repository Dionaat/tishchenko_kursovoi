package dao;

import domain.Security;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SecurityDAO {

    private Connection getConnection() throws SQLException {
        return new DbConnectionBuilder().getConnection();
    }

    public List<Security> findAll() {
        List<Security> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM security");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Security(
                        rs.getInt("id"),
                        rs.getInt("fin_asset_id"),
                        rs.getString("date_accommodation"),
                        rs.getString("date_report")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Security findById(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM security WHERE id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Security(
                        rs.getInt("id"),
                        rs.getInt("fin_asset_id"),
                        rs.getString("date_accommodation"),
                        rs.getString("date_report")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void insert(Security s) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO security(fin_asset_id, date_accommodation, date_report) VALUES (?,?,?)")) {

            ps.setInt(1, s.getFinAssetId());

            if (s.getDateAccommodation() == null || s.getDateAccommodation().isEmpty()) {
                ps.setNull(2, Types.DATE);
            } else {
                ps.setDate(2, Date.valueOf(s.getDateAccommodation()));
            }

            if (s.getDateReport() == null || s.getDateReport().isEmpty()) {
                ps.setNull(3, Types.DATE);
            } else {
                ps.setDate(3, Date.valueOf(s.getDateReport()));
            }

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Security s) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE security SET fin_asset_id=?, date_accommodation=?, date_report=? WHERE id=?")) {

            ps.setInt(1, s.getFinAssetId());

            if (s.getDateAccommodation() == null || s.getDateAccommodation().isEmpty()) {
                ps.setNull(2, Types.DATE);
            } else {
                ps.setDate(2, Date.valueOf(s.getDateAccommodation()));
            }

            if (s.getDateReport() == null || s.getDateReport().isEmpty()) {
                ps.setNull(3, Types.DATE);
            } else {
                ps.setDate(3, Date.valueOf(s.getDateReport()));
            }

            ps.setInt(4, s.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM security WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}