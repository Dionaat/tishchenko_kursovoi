package dao;

import domain.FinAsset;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FinAssetDAO {

    private Connection getConnection() throws SQLException {
        return new DbConnectionBuilder().getConnection();
    }

    public List<FinAsset> findAll() {
        List<FinAsset> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM fin_asset");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new FinAsset(
                        rs.getInt("id"),
                        rs.getInt("tiker_id"),
                        rs.getString("registration"),
                        rs.getString("data_registration"),
                        rs.getString("emitent"),
                        rs.getString("form_issue"),
                        rs.getDouble("principal"),
                        rs.getInt("amount")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public FinAsset findById(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM fin_asset WHERE id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new FinAsset(
                        rs.getInt("id"),
                        rs.getInt("tiker_id"),
                        rs.getString("registration"),
                        rs.getString("data_registration"),
                        rs.getString("emitent"),
                        rs.getString("form_issue"),
                        rs.getDouble("principal"),
                        rs.getInt("amount")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void insert(FinAsset f) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO fin_asset(tiker_id, registration, data_registration, emitent, form_issue, principal, amount) VALUES (?,?,?,?,?,?,?)")) {

            ps.setInt(1, f.getTikerId());
            ps.setString(2, f.getRegistration());

            if (f.getDataRegistration() == null || f.getDataRegistration().isEmpty()) {
                ps.setNull(3, Types.DATE);
            } else {
                ps.setDate(3, Date.valueOf(f.getDataRegistration()));
            }

            ps.setString(4, f.getEmitent());
            ps.setString(5, f.getFormIssue());
            ps.setDouble(6, f.getPrincipal());
            ps.setInt(7, f.getAmount());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(FinAsset f) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE fin_asset SET tiker_id=?, registration=?, data_registration=?, emitent=?, form_issue=?, principal=?, amount=? WHERE id=?")) {

            ps.setInt(1, f.getTikerId());
            ps.setString(2, f.getRegistration());

            if (f.getDataRegistration() == null || f.getDataRegistration().isEmpty()) {
                ps.setNull(3, Types.DATE);
            } else {
                ps.setDate(3, Date.valueOf(f.getDataRegistration()));
            }

            ps.setString(4, f.getEmitent());
            ps.setString(5, f.getFormIssue());
            ps.setDouble(6, f.getPrincipal());
            ps.setInt(7, f.getAmount());
            ps.setInt(8, f.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM fin_asset WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}