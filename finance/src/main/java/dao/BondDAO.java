package dao;

import domain.Bond;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BondDAO {

    private Connection getConnection() throws SQLException {
        return new DbConnectionBuilder().getConnection();
    }

    public List<Bond> findAll() {
        List<Bond> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM bond");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Bond(
                        rs.getInt("id"),
                        rs.getInt("fin_asset_id"),
                        rs.getString("data_repayment"),
                        rs.getInt("coupons_amount"),
                        rs.getDouble("coupons_rate")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Bond findById(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM bond WHERE id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Bond(
                        rs.getInt("id"),
                        rs.getInt("fin_asset_id"),
                        rs.getString("data_repayment"),
                        rs.getInt("coupons_amount"),
                        rs.getDouble("coupons_rate")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void insert(Bond b) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO bond(fin_asset_id, data_repayment, coupons_amount, coupons_rate) VALUES (?,?,?,?)")) {

            ps.setInt(1, b.getFinAssetId());

            if (b.getDataRepayment() == null || b.getDataRepayment().isEmpty()) {
                ps.setNull(2, Types.DATE);
            } else {
                ps.setDate(2, Date.valueOf(b.getDataRepayment()));
            }

            ps.setInt(3, b.getCouponsAmount());
            ps.setDouble(4, b.getCouponsRate());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Bond b) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE bond SET fin_asset_id=?, data_repayment=?, coupons_amount=?, coupons_rate=? WHERE id=?")) {

            ps.setInt(1, b.getFinAssetId());

            if (b.getDataRepayment() == null || b.getDataRepayment().isEmpty()) {
                ps.setNull(2, Types.DATE);
            } else {
                ps.setDate(2, Date.valueOf(b.getDataRepayment()));
            }

            ps.setInt(3, b.getCouponsAmount());
            ps.setDouble(4, b.getCouponsRate());
            ps.setInt(5, b.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM bond WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}