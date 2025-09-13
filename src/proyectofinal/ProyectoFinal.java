/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinal;
import Conexion.CreateConection;
import java.sql.SQLException;
// librerias para manipular datos
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;

        
/**
 *
 * @author oswit
 */
import Conexion.CreateConection;
import java.sql.SQLException;
    
public class ProyectoFinal {
    public static void main(String[] args) throws SQLException{
        CreateConection conexionPostgres = new CreateConection();
        conexionPostgres.getConection ();
        Connection con= conexionPostgres.getConection();
        try {
            Statement smt =  con.createStatement();
String qry = "insert into public.cliente (nombre, apellido, limite_credito)" +       
" values ('Pedro', 'Pedrito', 1000)";
           int filasInsertadas = smt.executeUpdate(qry);
           System.out.println("Total de Registros insertados "+filasInsertadas);
           smt.close();
           } catch (SQLException e) {
               e.getMessage ();
           }

    }
}   