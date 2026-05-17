

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VentanaPrincipal extends JFrame {

    private final SolverReinas solver;
    private final TableroPanel tableroPanel;
    private final JTextField txtFila;
    private final JTextField txtColumna;
    private final JLabel lblEstado;

    public VentanaPrincipal() {
        solver = new SolverReinas();
        tableroPanel = new TableroPanel();
        txtFila = new JTextField(5);
        txtColumna = new JTextField(5);
        lblEstado = new JLabel("Listo para resolver.");

        setTitle("Trabajo de Estructuras - 8 Reinas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelSuperior.setBorder(BorderFactory.createTitledBorder("Opciones"));

        panelSuperior.add(new JLabel("Fila inicial (1-8):"));
        panelSuperior.add(txtFila);
        panelSuperior.add(new JLabel("Columna inicial (1-8):"));
        panelSuperior.add(txtColumna);

        JButton btnResolverVacio = new JButton("Resolver tablero vac\u00EDo");
        JButton btnResolverInicial = new JButton("Resolver con reina inicial");
        JButton btnLimpiar = new JButton("Limpiar");

        panelSuperior.add(btnResolverVacio);
        panelSuperior.add(btnResolverInicial);
        panelSuperior.add(btnLimpiar);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        lblEstado.setFont(new Font("Arial", Font.PLAIN, 14));
        panelInferior.add(lblEstado);

        add(panelSuperior, BorderLayout.NORTH);
        add(tableroPanel, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        btnResolverVacio.addActionListener(e -> resolverTableroVacio());
        btnResolverInicial.addActionListener(e -> resolverConReinaInicial());
        btnLimpiar.addActionListener(e -> limpiarTodo());

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void resolverTableroVacio() {
        solver.limpiarTablero();

        if (solver.resolver()) {
            tableroPanel.actualizarTablero(solver.getReinas(), -1, -1);
            lblEstado.setText("Soluci\u00F3n encontrada desde tablero vac\u00EDo.");
        } else {
            tableroPanel.limpiar();
            lblEstado.setText("No se encontr\u00F3 soluci\u00F3n.");
        }
    }

    private void resolverConReinaInicial() {
        try {
            int fila = Integer.parseInt(txtFila.getText().trim()) - 1;
            int columna = Integer.parseInt(txtColumna.getText().trim()) - 1;

            if (!solver.colocarReinaInicial(fila, columna)) {
                JOptionPane.showMessageDialog(this, "La fila y la columna deben estar entre 1 y 8.");
                return;
            }

            boolean resuelto = solver.resolver();

            tableroPanel.actualizarTablero(
                solver.getReinas(),
                solver.getFilaInicial(),
                solver.getColumnaInicial()
            );

            if (resuelto) {
                lblEstado.setText("Soluci\u00F3n encontrada con reina inicial en (" + (fila + 1) + ", " + (columna + 1) + ").");
            } else {
                lblEstado.setText("No existe soluci\u00F3n con esa reina inicial.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Debes escribir n\u00FAmeros enteros entre 1 y 8.");
        }
    }

    private void limpiarTodo() {
        solver.limpiarTablero();
        tableroPanel.limpiar();
        txtFila.setText("");
        txtColumna.setText("");
        lblEstado.setText("Tablero limpio.");
    }
}