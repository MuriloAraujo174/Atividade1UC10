package data;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FilmesDao {
    
    // campos de acesso ao banco de dados 
    String url = "jdbc:mysql://localhost/cenaflix"; // colocr o caminho do seu banco de dados
    String user = "root"; // trocar para o seu usuario de acesso
    String password = ""; // colocar sua senha de acesso
    
    // bibliotecas de acesso ao banco e comandos sql
    
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    
    // metodos de conexão, amazenamento
    
    public boolean conectar() throws ClassNotFoundException, SQLException {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
            return true;
        } catch (SQLException ex ) {
            System.out.println("Erro ao conectar" + ex.getMessage());
            return false;
        }
 
    }
    
    public int cadastra(Filmes filme) {
        
        int status;
        
        try {
            ps = conn.prepareStatement("insert into filmes (nome, datalancamento, categoria) value (?, ?, ?) ");
            ps.setString(1, filme.getNome());
            ps.setString(2, filme.getData());
            ps.setString(3, filme.getCategoria());
            
            status = ps.executeUpdate();
            
            return status;
        } catch (SQLException ex) {
            System.out.println("Erro no cadastro " + ex.getMessage());
            return ex.getErrorCode();
        }
        
    }
    
    public void desconectar() {
        try {
            conn.close();
        } catch (SQLException ex) {
            
        }
 
       
    }
    
}
