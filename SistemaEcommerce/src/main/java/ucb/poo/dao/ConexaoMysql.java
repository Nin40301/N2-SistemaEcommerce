package ucb.poo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexão com o MySQL por variáveis de ambiente.
 *
 * Configure antes de rodar (no terminal ou nas configurações de execução):
 *   DB_URL=jdbc:mysql://localhost:3306/ecommerce
 *   DB_USUARIO=root
 *   DB_SENHA=<sua senha local do MySQL>
 *
 * Sem DB_SENHA, a conexão falha com uma mensagem clara. A senha nunca
 * fica escrita no código e nunca vai para o GitHub.
 */
public class ConexaoMysql implements InterfaceConexao {
    private static final String URL =
            System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/ecommerce");
    private static final String USUARIO =
            System.getenv().getOrDefault("DB_USUARIO", "root");
    private static final String SENHA = System.getenv("DB_SENHA");

    @Override
    public Connection obterConexao() throws Exception {
        if (SENHA == null || SENHA.isBlank()) {
            throw new Exception(
                    "DB_SENHA não definida. Defina a variável de ambiente DB_SENHA "
                    + "com a senha local do MySQL antes de rodar o projeto.");
        }
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("Conexao com o banco de dados estabelecida com sucesso!");
            return conexao;
        } catch (ClassNotFoundException e) {
            throw new Exception("Driver JDBC do MySQL nao encontrado: \n" + e.getMessage());
        } catch (SQLException e) {
            throw new Exception("Erro ao conectar ao banco de dados: \n" + e.getMessage());
        }
    }

    @Override
    public void fecharConexao(Connection conexao) {
        if (conexao != null) {
            try {
                conexao.close();
                System.out.println("Conexao com o banco de dados fechada com sucesso!");
            } catch (SQLException e) {
                System.err.println("Erro ao fechar a conexao com banco de dados: " + e.getMessage());
            }
        }
    }
}
