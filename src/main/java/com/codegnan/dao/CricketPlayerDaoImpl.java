package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.dto.CricketPlayer;
import com.codegnan.factory.ConnectionFactory;

public class CricketPlayerDaoImpl implements CricketPlayerDao {

    @Override
    public String save(CricketPlayer p) {
        String status = "failure";
        try {
            if (findById(p.getId()) == null) {
                Connection con = ConnectionFactory.getConnection();
                PreparedStatement ps =
                  con.prepareStatement("INSERT INTO cricket_player VALUES(?,?,?,?,?,?)");
                ps.setInt(1, p.getId());
                ps.setString(2, p.getName());
                ps.setString(3, p.getRole());
                ps.setInt(4, p.getMatches());
                ps.setInt(5, p.getRuns());
                ps.setInt(6, p.getWickets());
                if (ps.executeUpdate() == 1)
                    status = "success";
                con.close();
            } else status = "existed";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public CricketPlayer findById(int id) {
        CricketPlayer p = null;
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
              con.prepareStatement("SELECT * FROM cricket_player WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new CricketPlayer(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("role"),
                    rs.getInt("matches"),
                    rs.getInt("runs"),
                    rs.getInt("wickets")
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }

    @Override
    public List<CricketPlayer> findAll() {
        List<CricketPlayer> list = new ArrayList<>();
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
              con.prepareStatement("SELECT * FROM cricket_player");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new CricketPlayer(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("role"),
                    rs.getInt("matches"),
                    rs.getInt("runs"),
                    rs.getInt("wickets")
                ));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public String update(CricketPlayer p) {
        String status = "failure";
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "UPDATE cricket_player SET name=?,role=?,matches=?,runs=?,wickets=? WHERE id=?");
            ps.setString(1, p.getName());
            ps.setString(2, p.getRole());
            ps.setInt(3, p.getMatches());
            ps.setInt(4, p.getRuns());
            ps.setInt(5, p.getWickets());
            ps.setInt(6, p.getId());
            if (ps.executeUpdate() == 1)
                status = "success";
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public String deleteById(int id) {
        String status = "failure";
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
              con.prepareStatement("DELETE FROM cricket_player WHERE id=?");
            ps.setInt(1, id);
            if (ps.executeUpdate() == 1)
                status = "success";
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
