package com.example.api.examenparcial.DAO;
/* Autor: Dilan Salazar
Fecha: 2025-06-12
Descripción: Clase de Acceso a Datos (DAO) para gestionar operaciones
CRUD en la tabla 'pacientes'.
*/
import com.example.api.examenparcial.Models.Paciente;
import com.example.api.examenparcial.Utils.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {
    /**
     * Recupera todos los registros de la tabla pacientes.
     * @return Lista de objetos Paciente.
     */
    public List<Paciente> findAll() {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, correo, edad, historial FROM pacientes";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Paciente p = new Paciente();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setCorreo(rs.getString("correo"));
                p.setEdad(rs.getInt("edad"));
                p.setHistorial(rs.getString("historial"));
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    /**
     * Busca un registro específico por su ID.
     * @param id Identificador del paciente.
     * @return Objeto Paciente si se encuentra, o null si no existe.
     */
    public Paciente find(int id) {
        String sql = "SELECT id, nombre, correo, edad, historial FROM pacientes WHERE id = ?";
        Paciente p = null;

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Paciente();
                    p.setId(rs.getInt("id"));
                    p.setNombre(rs.getString("nombre"));
                    p.setCorreo(rs.getString("correo"));
                    p.setEdad(rs.getInt("edad"));
                    p.setHistorial(rs.getString("historial"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
    /**
     * Inserta un nuevo paciente en la base de datos.
     * @param paciente Objeto con los datos a guardar.
     * @return true si la inserción fue exitosa, false en caso contrario.
     */
    public boolean save(Paciente paciente) {
        String sql = "INSERT INTO pacientes (nombre, correo, edad, historial) VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, paciente.getNombre());
            ps.setString(2, paciente.getCorreo());
            ps.setInt(3, paciente.getEdad());
            ps.setString(4, paciente.getHistorial());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    /**
     * Actualiza los datos de un paciente existente.
     * @param id ID del paciente a modificar.
     * @param paciente Objeto con los nuevos datos.
     * @return true si la actualización fue exitosa.
     */
    public boolean update(int id, Paciente paciente) {
        String sql = "UPDATE pacientes SET nombre=?, correo=?, edad=?, historial=? WHERE id=?";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, paciente.getNombre());
            ps.setString(2, paciente.getCorreo());
            ps.setInt(3, paciente.getEdad());
            ps.setString(4, paciente.getHistorial());
            ps.setInt(5, id); // El ID va al final en el WHERE

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    /**
     * Elimina físicamente un registro de la base de datos.
     * @param id ID del paciente a eliminar.
     * @return true si se eliminó correctamente.
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM pacientes WHERE id = ?";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}