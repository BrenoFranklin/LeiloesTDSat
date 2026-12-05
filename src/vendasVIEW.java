import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends JFrame {

    public vendasVIEW() {
        super("Vendas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"ID", "Nome", "Valor", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };

        ProdutosDAO produtosDAO = new ProdutosDAO();
        for (ProdutosDTO produto : produtosDAO.listarProdutosVendidos()) {
            modelo.addRow(new Object[]{
                produto.getId(),
                produto.getNome(),
                produto.getValor(),
                produto.getStatus()
            });
        }

        JTable tabela = new JTable(modelo);
        JButton voltar = new JButton("Voltar");
        voltar.addActionListener(evento -> dispose());

        JPanel botoes = new JPanel();
        botoes.add(voltar);

        JPanel conteudo = new JPanel(new BorderLayout(0, 12));
        conteudo.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        conteudo.add(new JLabel("Produtos vendidos", SwingConstants.CENTER),
                BorderLayout.NORTH);
        conteudo.add(new JScrollPane(tabela), BorderLayout.CENTER);
        conteudo.add(botoes, BorderLayout.SOUTH);

        setContentPane(conteudo);
        setSize(560, 340);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new vendasVIEW().setVisible(true));
    }
}