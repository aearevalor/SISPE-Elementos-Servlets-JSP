package com.sispe.elementos.dao;

import com.sispe.elementos.config.ConexionDB;
import com.sispe.elementos.model.Elemento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Operaciones CRUD y consultas SQL seguras para la tabla elementos.
 */
public class ElementoDAO {

    public boolean insertarElemento(Elemento el) {
        String sql = "INSERT INTO elementos (codigo, nombre, categoria, estado, valor_estimado) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, el.getCodigo());
            ps.setString(2, el.getNombre());
            ps.setString(3, el.getCategoria());
            ps.setString(4, el.getEstado());
            ps.setBigDecimal(5, el.getValorEstimado());

            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error en DAO insertarElemento: " + ex.getMessage());
            return false;
        }
    }

    public List<Elemento> consultarTodos() {
        List<Elemento> lista = new ArrayList<>();
        String sql = "SELECT id_elemento, codigo, nombre, categoria, estado, valor_estimado, fecha_registro FROM elementos ORDER BY id_elemento DESC";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Elemento el = new Elemento(
                        rs.getInt("id_elemento"),
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("categoria"),
                        rs.getString("estado"),
                        rs.getBigDecimal("valor_estimado"),
                        rs.getTimestamp("fecha_registro")
                );
                lista.add(el);
            }
        } catch (SQLException ex) {
            System.err.println("Error en DAO consultarTodos: " + ex.getMessage());
        }
        return lista;
    }

    public Elemento buscarPorCodigo(String codigo) {
        String sql = "SELECT id_elemento, codigo, nombre, categoria, estado, valor_estimado, fecha_registro FROM elementos WHERE codigo = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Elemento(
                            rs.getInt("id_elemento"),
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getString("categoria"),
                            rs.getString("estado"),
                            rs.getBigDecimal("valor_estimado"),
                            rs.getTimestamp("fecha_registro")
                    );
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error en DAO buscarPorCodigo: " + ex.getMessage());
        }
        return null;
    }

    public boolean actualizarEstadoElemento(int idElemento, String nuevoEstado) {
        String sql = "UPDATE elementos SET estado = ? WHERE id_elemento = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setInt(2, idElemento);

            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error en DAO actualizarEstadoElemento: " + ex.getMessage());
            return false;
        }
    }

    public boolean eliminarElemento(int idElemento) {
        String sql = "DELETE FROM elementos WHERE id_elemento = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idElemento);

            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error en DAO eliminarElemento: " + ex.getMessage());
            return false;
        }
    }
}

