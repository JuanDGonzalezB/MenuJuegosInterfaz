import javax.swing.*;

public class MenuPrincipal {
    private JPanel panelPrincipal;
    private JLabel MENÚDEJUEGOSLabel;
    private JButton a1JUEGODEPAREJASButton;
    private JButton a2TRESENRAYAButton;
    private JButton a3AHORCADOButton;

    public MenuPrincipal() {
        // Conectar botón Juego de Parejas
        a1JUEGODEPAREJASButton.addActionListener(e -> {
            // Crear y mostrar el juego
            JuegoParejas juego = new JuegoParejas();
            juego.mostrarVentana();
        });
    }

    public JPanel getPanelPrincipal() {
        return panelPrincipal;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MenuPrincipal menu = new MenuPrincipal();
            menu.mostrarVentana();
        });
    }

    public void mostrarVentana() {
        JFrame frame = new JFrame("Menú de Juegos");
        frame.setContentPane(panelPrincipal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(500, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}