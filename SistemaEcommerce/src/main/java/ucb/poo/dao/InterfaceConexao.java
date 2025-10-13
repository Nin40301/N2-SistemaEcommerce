package ucb.poo.dao;

import java.sql.Connection;

/**
 *
 * @author miguel
 */
public interface InterfaceConexao {
    
    Connection obterConexao() throws Exception;
    void fecharConexao(Connection conexao);
    
}
