package dao;

import interfaces.IVisit;
import models.Visit;
import util.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class VisitDao implements IVisit {

    @Override
    public void agregar(Visit visita) {
        String sql = "INSERT INTO visit (visitor_name, visitor_document, visitor_email, host_name, reason) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, visita.getVisitorName());
            ps.setString(2, visita.getVisitorDocument());
            ps.setString(3, visita.getVisitorEmail());
            ps.setString(4, visita.getHostName());
            ps.setString(5, visita.getReason());

            ps.executeUpdate();
            System.out.println("Visita agregada correctamente");

        } catch (Exception e) {
            System.err.println("Error al agregar visita: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Visit> obtenerVisitas() {
        ArrayList<Visit> visitas = new ArrayList<>();
        String sql = "SELECT * FROM visit ORDER BY visitor_name ASC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Visit v = new Visit(
                        rs.getString("visitor_name"),
                        rs.getString("visitor_document"),
                        rs.getString("visitor_email"),
                        rs.getString("host_name"),
                        rs.getString("reason")
                );

                // Si tu clase Visit tiene un campo id con setId
                v.setId(rs.getLong("id"));

                visitas.add(v);
            }

        } catch (Exception e) {
            System.err.println("Error al obtener visitas: " + e.getMessage());
        }

        return visitas;
    }
}
