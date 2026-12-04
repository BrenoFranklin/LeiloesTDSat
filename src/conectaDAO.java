import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class conectaDAO {

    public Connection connectDB() {
        String url = "jdbc:mysql://localhost:3306/uc11";
        String usuario = "root";
        String senha = System.getenv().getOrDefault("UC11_DB_PASSWORD", "");

        try {
            return DriverManager.getConnection(url, usuario, senha);
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(
                    null,
                    "Não foi possível conectar ao banco uc11: " + erro.getMessage()
            );
            return null;
        }
    }
}