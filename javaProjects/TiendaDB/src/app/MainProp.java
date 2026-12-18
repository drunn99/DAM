package app;
import java.sql.DatabaseMetaData;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import connection.DBConnectionProp;
import dao.ClienteDAO;
import model.Cliente;

public class MainProp {


    public static void main(String[] args) {
        ClienteDAO cDAO = new ClienteDAO();
        cDAO.resetAutoIncrement();

        Cliente clienteTest = new Cliente("Madrid","Manolo","manolete@gmail.com");
        int resultInsert = cDAO.insertClientes(clienteTest);
        System.out.println(resultInsert == 0 ? "Inserción correcta" : "Falló la inserción");

        List<Cliente> allClientes = cDAO.getClientes();
        System.out.println(allClientes);

        Cliente createdCliente = null;

        for(Cliente cli : allClientes) {
            if(cli.getNombre().equalsIgnoreCase("Manolo")){
                createdCliente = cli;
            }
        }

        if(createdCliente != null) {
            int resultUpdate = cDAO.updateCliente(createdCliente,"","Valladolid","");
            System.out.println(resultUpdate == 0 ? "Actualización correcta" : "Falló la actualización");
        }

        int resultDelete = cDAO.borrarCliente(createdCliente);
        System.out.println(resultDelete == 0 ? "Borrado correcto" : "Falló el borrado");

        Cliente foundClient = cDAO.getClienteById(1);
        System.out.println("Cliente con ID = 1 Encontrado: " + foundClient);

        /*
        //CONEXIÓN CON PROPIEDADES
        try (Connection con = DBConnectionProp.conectarBD()) {
            DatabaseMetaData meta = con.getMetaData();
            System.out.println("Conectado a la base de datos " + con.getCatalog());
            System.out.println("Servidor: " + meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion());
        } catch (SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState() + "  Código: " + e.getErrorCode());
        }
        */
    }

}
