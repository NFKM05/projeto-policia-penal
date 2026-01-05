package dao;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;


import model.User;


public class UserDAO extends DAO {

    public boolean validarLogin(String user, String password) {
        String sql = "SELECT 1 FROM registro_usuarios WHERE user = ? AND password = ?";

        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao tentar validar login:\n"+ e.getMessage(),"Erro de Conexão", JOptionPane.ERROR_MESSAGE);
        }

        return false;
    }


    public boolean adicionarCad(User usuario){
        String sql = "INSERT INTO registro_usuarios (user, password, cpf, email) VALUES (?, ?, ?, ?);";

        try(Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, usuario.getUser());
            stmt.setString(2, usuario.getPassword());
            stmt.setString(3, usuario.getCpf());
            stmt.setString(4, usuario.getEmail());           

            int row = stmt.executeUpdate();
            return row > 0;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean usuarioExiste(String usuario) {
        String sql = "SELECT COUNT(*) FROM registro_usuarios WHERE user = ?";
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, usuario);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean cpfExiste(String cpf) {
        String sql = "SELECT COUNT(*) FROM registro_usuarios WHERE cpf = ?";
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cpf);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean emailExiste(String email) {
        String sql = "SELECT COUNT(*) FROM registro_usuarios WHERE email = ?";
        try (Connection conn = DriverManager.getConnection(URL, ACCESS, PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

