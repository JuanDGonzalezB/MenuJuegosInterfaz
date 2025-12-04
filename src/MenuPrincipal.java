import javax.swing.*;

public class MenuPrincipal {
    private JPanel panelPrincipal;
    private JLabel MENÚDEJUEGOSLabel;
    private JButton a1JUEGODEPAREJASButton;
    private JButton a2TRESENRAYAButton;
    private JButton a3AHORCADOButton;

    public MenuPrincipal() {
        a1JUEGODEPAREJASButton.addActionListener(e -> {
            JuegoParejas juego = new JuegoParejas();
            juego.mostrarVentana();
        });

        a2TRESENRAYAButton.addActionListener(e -> {
            TresEnRayaGUI juego = new TresEnRayaGUI();
            juego.mostrarVentana();
        });

        a3AHORCADOButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(panelPrincipal,
                    "Juego del Ahorcado\nPróximamente...");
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