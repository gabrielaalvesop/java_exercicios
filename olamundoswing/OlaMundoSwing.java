package olamundoswing;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class OlaMundoSwing {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(OlaMundoSwing::criarTela);
    }

    private static void criarTela() {

        JFrame frame = new JFrame("Java");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JLabel lblMensagem = new JLabel("", JLabel.CENTER);

        JButton btnClique = new JButton("Clique em mim");
        btnClique.addActionListener(e ->
            lblMensagem.setText("Olá, mundo!")
        );

        frame.add(lblMensagem, BorderLayout.CENTER);
        frame.add(btnClique, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
