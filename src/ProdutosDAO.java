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

    public ArrayList<ProdutosDTO> listarProdutos() {
        return new ArrayList<>();
    }
}