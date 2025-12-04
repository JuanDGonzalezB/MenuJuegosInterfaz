import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.ArrayList;

public class JuegoParejas {
    private JPanel panelJuego;
    private JButton volverAlMenúButton;
    private JButton button2;  // Carta 1
    private JButton button3;  // Carta 2
    private JButton button4;  // Carta 3
    private JButton button5;  // Carta 4
    private JButton button6;  // Carta 5
    private JButton button7;  // Carta 6
    private JButton button8;  // Carta 7
    private JButton button9;  // Carta 8

    private JButton primeraCarta = null;
    private JButton segundaCarta = null;
    private int parejasEncontradas = 0;
    private final int TOTAL_PARES = 4;

    private String[] valores = {"A", "B", "C", "D", "A", "B", "C", "D"};
    private String[] valoresOcultos = new String[8];

    public JuegoParejas() {
        volverAlMenúButton.setText("Volver al Menú");
        volverAlMenúButton.addActionListener(e -> volverAlMenu());

        mezclarCartas();

        JButton[] cartas = {button2, button3, button4, button5,
                button6, button7, button8, button9};

        for (int i = 0; i < cartas.length; i++) {
            final int index = i;
            cartas[i].setText("?");
            cartas[i].setFont(new Font("Arial", Font.BOLD, 24));
            cartas[i].setBackground(Color.LIGHT_GRAY);

            cartas[i].addActionListener(e -> {
                if (primeraCarta != null && segundaCarta != null) {
                    return;
                }

                JButton cartaClickeada = (JButton) e.getSource();
                voltearCarta(cartaClickeada, index);
            });
        }
    }

    private void mezclarCartas() {
        ArrayList<String> listaValores = new ArrayList<>();
        for (String valor : valores) {
            listaValores.add(valor);
        }
        Collections.shuffle(listaValores);

        for (int i = 0; i < valoresOcultos.length; i++) {
            valoresOcultos[i] = listaValores.get(i);
        }
    }

    private void voltearCarta(JButton carta, int indice) {
        if (!carta.getText().equals("?") ||
                (primeraCarta != null && segundaCarta != null)) {
            return;
        }

        carta.setText(valoresOcultos[indice]);
        carta.setBackground(Color.WHITE);

        if (primeraCarta == null) {
            primeraCarta = carta;
        } else {
            segundaCarta = carta;
            verificarPareja();
        }
    }

    private void verificarPareja() {
        if (primeraCarta.getText().equals(segundaCarta.getText())) {
            parejasEncontradas++;
            primeraCarta.setEnabled(false);
            segundaCarta.setEnabled(false);
            primeraCarta.setBackground(Color.GREEN);
            segundaCarta.setBackground(Color.GREEN);

            if (parejasEncontradas == TOTAL_PARES) {
                JOptionPane.showMessageDialog(panelJuego,
                        "¡Felicidades! Encontraste todas las parejas.",
                        "Juego Completado",
                        JOptionPane.INFORMATION_MESSAGE);
            }

            resetearSeleccion();
        } else {
            Timer timer = new Timer(1000, e -> {
                primeraCarta.setText("?");
                segundaCarta.setText("?");
                primeraCarta.setBackground(Color.LIGHT_GRAY);
                segundaCarta.setBackground(Color.LIGHT_GRAY);
                resetearSeleccion();
            });
            timer.setRepeats(false);
            timer.start();
        }
    }

    private void resetearSeleccion() {
        primeraCarta = null;
        segundaCarta = null;
    }

    public void mostrarVentana() {
        JFrame frame = new JFrame("Juego de Parejas - Memoria");
        frame.setContentPane(panelJuego);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void volverAlMenu() {
        JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(panelJuego);
        frame.dispose();
        new MenuPrincipal().mostrarVentana();
    }
}