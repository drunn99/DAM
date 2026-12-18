package dao;

import connection.DBConnectionProp;
import model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    public static void guardar(Cliente newCliente) {

    }

    public List<Cliente> getClientes(){
        String sql = "SELECT id, nombre, ciudad, email FROM clientes ORDER BY id DESC";
        List<Cliente> clientes = new ArrayList<>();
        try(Connection con = DBConnectionProp.conectarBD();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);)
        {
            System.out.println(sql);
            while(rs.next()) {
                clientes.add(new Cliente(rs.getInt("id"),rs.getString("ciudad"),rs.getString("nombre"),rs.getString("email")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        return clientes;
    }

    public int insertClientes(Cliente newCliente) {
        String sql = String.format("INSERT INTO clientes (nombre, ciudad, email) VALUES ('%s','%s','%s')",newCliente.getNombre(),newCliente.getCiudad(),newCliente.getEmail());
        try(Connection con = DBConnectionProp.conectarBD();
            Statement st = con.createStatement();)
        {
            System.out.println(sql);
            int inserted = st.executeUpdate(sql);
            if(inserted < 0){
                return -1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        return 0;
    }

    public int borrarCliente(Cliente deleteCliente) {
        if(deleteCliente != null) {
            String sql = String.format("DELETE FROM clientes WHERE id = %s", deleteCliente.getId());
            List<Cliente> clientes = new ArrayList<>();
            try(Connection con = DBConnectionProp.conectarBD();
                Statement st = con.createStatement();)
            {
                System.out.println(sql);
                int deleted = st.executeUpdate(sql);
                if(deleted < 0){
                    return -1;
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }

            return 0;
        }
        return -1;
    }

    public int updateCliente(Cliente updateClient, String newNombre, String newCiudad, String newEmail) {
        String sql = String.format("UPDATE clientes SET newFields WHERE id = %d",updateClient.getId());
        String newField = "";
        if(newNombre.length() != 0) {
            newField += String.format("nombre = '%s'", newNombre);
        }

        if(newCiudad.length() != 0) {
            newField += newField.length() == 0 ? String.format("ciudad = '%s'", newCiudad) : String.format(", ciudad = '%s'", newCiudad);
        }

        if(newEmail.length() != 0) {
            newField += newField.length() == 0 ? String.format("email = '%s'", newCiudad) : String.format(", email = '%s'", newCiudad);
        }

        sql = sql.replace("newFields", newField);

        System.out.println(sql);

        try(Connection con = DBConnectionProp.conectarBD();
            Statement st = con.createStatement();)
        {
            int updated = st.executeUpdate(sql);
            if(updated < 0){
                return -1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        return 0;
    }

    public Cliente getClienteById(int id) {
        String sql = String.format("SELECT id, ciudad, nombre, email FROM clientes WHERE id = %d", id);
        try(Connection con = DBConnectionProp.conectarBD();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);)
        {
            System.out.println(sql);
            if (rs.next()) {
                return new Cliente(
                        rs.getInt("id"),
                        rs.getString("ciudad"),
                        rs.getString("nombre"),
                        rs.getString("email"));
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void resetAutoIncrement(){
        String sql = "ALTER TABLE clientes AUTO_INCREMENT = 1";
        List<Cliente> clientes = new ArrayList<>();
        try(Connection con = DBConnectionProp.conectarBD();
            Statement st = con.createStatement();)
        {
            st.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
