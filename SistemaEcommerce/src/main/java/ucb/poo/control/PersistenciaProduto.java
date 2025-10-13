package ucb.poo.control;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ucb.poo.dao.InterfaceConexao;
import ucb.poo.dao.ConexaoMysql;
import ucb.poo.model.Produto;

/**
 *
 * @author miguel
 */
public class PersistenciaProduto {
    private final InterfaceConexao conexaoBD = new ConexaoMysql();
    
    public List<Produto> listarTodos() {
        
        Connection conexao = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Produto> produtos = new ArrayList<>();
        
        try {
            conexao = conexaoBD.obterConexao();
            String sql = "SELECT * FROM produtos";
            stmt = conexao.prepareStatement(sql);
            rs = stmt.executeQuery();
                while(rs.next()){
                    Produto produto = new Produto(
                    rs.getLong("id"),
                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getDouble("preco"),
                    rs.getInt("quantidade_estoque")
                    );
                produtos.add(produto);
            }   
        } catch (Exception e){
            System.out.println("Erro ao listar produtos: \n" + e.getMessage());
            System.out.println("\n");
        } finally {
            fecharRecursos(conexao, stmt, rs);
        }
        
        return produtos;
        
    }
    
    private void fecharRecursos(Connection conexao, PreparedStatement stmt, ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar ResultSet: " + e.getMessage());
            }
        }
        
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar PreparedStatement: " + e.getMessage());
            }
        }
        
        if (conexao != null) {
            conexaoBD.fecharConexao(conexao); 
        }
    }
}
