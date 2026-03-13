package com.mycompany.clickclockorganize;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlarmaDAO {

    public List<Alarma> obtenerTodas() {
        List<Alarma> lista = new ArrayList<>();
        String sql = "SELECT id, hora, tono, dias, posponer, activa FROM alarmas ORDER BY id DESC";
        try (Connection cn = ConexionDAO.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Alarma a = new Alarma();
                a.setId(rs.getInt("id"));
                a.setHora(rs.getString("hora"));
                a.setTono(rs.getString("tono"));
                a.setDias(rs.getString("dias"));          // se guarda como "L,M,X"
                a.setPosponer(rs.getInt("posponer"));
                a.setActiva(rs.getBoolean("activa"));     // en MySQL es TINYINT(1)
                lista.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Alarma guardar(Alarma a) {
        String sql = "INSERT INTO alarmas(hora, tono, dias, posponer, activa) VALUES(?,?,?,?,?)";
        try (Connection cn = ConexionDAO.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, a.getHora());
            ps.setString(2, a.getTono());
            ps.setString(3, a.getDias());        // "L,M,X"
            ps.setInt(4, a.getPosponer());
            ps.setBoolean(5, a.isActiva());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    a.setId(keys.getInt(1));     // asigna el id generado
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return a;
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM alarmas WHERE id = ?";
        try (Connection cn = ConexionDAO.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void actualizar(Alarma a) {
        String sql = "UPDATE alarmas SET hora=?, tono=?, dias=?, posponer=?, activa=? WHERE id=?";
        try (Connection cn = ConexionDAO.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, a.getHora());
            ps.setString(2, a.getTono());
            ps.setString(3, a.getDias());
            ps.setInt(4, a.getPosponer());
            ps.setBoolean(5, a.isActiva());
            ps.setInt(6, a.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}