package ucb.poo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author miguel
 */
public class ConexaoMysql implements InterfaceConexao {
    private static final String URL = "jdbc:mysql://localhost:3306/ecommerce";
    private static final String USUARIO = "root";
    private static final String SENHA = "catolica";
    
    @Override
    public Connection obterConexao() throws Exception{
        try{
          Class.forName("com.mysql.cj.jdbc.Driver");
          Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
          System.out.println("Conexao com o banco de dados estabelecida com sucesso!");
          return conexao;
        } catch(ClassNotFoundException e){
            throw new Exception("Driver JDBC do MySQL nao encontrado: \n" + e.getMessage());
        } catch(SQLException e){
            throw new Exception("Erro ao conectar ao banco de dados: \n" + e.getMessage());
        }
        
    }

    @Override
    public void fecharConexao(Connection conexao) {
        if(conexao != null){
            try {
                conexao.close();
                System.out.println("Conexao com o banco de dados fechada com sucesso!");
            } catch(SQLException e){
                System.err.println("Erro ao fechar a conexao com banco de dados: " + e.getMessage());
            }
        }
    }
}
