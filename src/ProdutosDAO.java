import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ProdutosDAO {

    private static final Logger LOGGER =
            Logger.getLogger(ProdutosDAO.class.getName());

    public boolean cadastrarProduto(ProdutosDTO produto) {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try (Connection conexao = new conectaDAO().connectDB()) {
            if (conexao == null) {
                return false;
            }

            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setString(1, produto.getNome());
                comando.setInt(2, produto.getValor());
                comando.setString(3, produto.getStatus());

                return comando.executeUpdate() == 1;
            }
        } catch (SQLException erro) {
            LOGGER.log(Level.WARNING, "Falha ao cadastrar o produto.", erro);
            return false;
        }
    }

            public boolean venderProduto(int id) {
        String sql = "UPDATE produtos SET status = ? WHERE id = ? AND status = ?";

        try (Connection conexao = new conectaDAO().connectDB()) {
            if (conexao == null) {
                return false;
            }

            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setString(1, "Vendido");
                comando.setInt(2, id);
                comando.setString(3, "A Venda");

                return comando.executeUpdate() == 1;
            }
        } catch (SQLException erro) {
            LOGGER.log(Level.WARNING, "Falha ao vender o produto.", erro);
            return false;
        }
    }
    public ArrayList<ProdutosDTO> listarProdutos() {
        return consultarProdutos(null);
    }

    public ArrayList<ProdutosDTO> listarProdutosVendidos() {
        return consultarProdutos("Vendido");
    }

    private ArrayList<ProdutosDTO> consultarProdutos(String status) {
        String sql = "SELECT id, nome, valor, status FROM produtos";
        if (status != null) {
            sql += " WHERE status = ?";
        }
        sql += " ORDER BY id";

        ArrayList<ProdutosDTO> produtos = new ArrayList<>();

        try (Connection conexao = new conectaDAO().connectDB()) {
            if (conexao == null) {
                return produtos;
            }

            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                if (status != null) {
                    comando.setString(1, status);
                }

                try (java.sql.ResultSet resultado = comando.executeQuery()) {
                    while (resultado.next()) {
                        ProdutosDTO produto = new ProdutosDTO();
                        produto.setId(resultado.getInt("id"));
                        produto.setNome(resultado.getString("nome"));
                        produto.setValor(resultado.getObject("valor", Integer.class));
                        produto.setStatus(resultado.getString("status"));
                        produtos.add(produto);
                    }
                }
            }
        } catch (SQLException erro) {
            LOGGER.log(Level.WARNING, "Falha ao listar os produtos.", erro);
            return new ArrayList<>();
        }

        return produtos;
    }
}