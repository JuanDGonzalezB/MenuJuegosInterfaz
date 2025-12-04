import javax.swing.*;
import java.awt.*;

public class TresEnRayaGUI {
    private JPanel panelJuego;
    private JLabel estadoLabel;
    private JButton b00;
    private JButton b01;
    private JButton b02;
    private JButton b10;
    private JButton b11;
    private JButton b12;
    private JButton b20;
    private JButton b21;
    private JButton b22;
    private JButton volverButton;

    private String jugadorActual = "X";
    private boolean juegoTerminado = false;
    private int movimientos = 0;

    public TresEnRayaGUI() {
        volverButton.addActionListener(e -> volverAlMenu());

        JButton[][] tablero = {
                {b00, b01, b02},
                {b10, b11, b12},
                {b20, b21, b22}
        };

        for (int fila = 0; fila < 3; fila++) {
            for (int col = 0; col < 3; col++) {
                JButton boton = tablero[fila][col];
                boton.setFont(new Font("Arial", Font.BOLD, 40));
                boton.setFocusPainted(false);

                final int f = fila;
                final int c = col;

                boton.addActionListener(e -> {
                    if (!juegoTerminado && boton.getText().isEmpty()) {
                        hacerMovimiento(boton, f, c, tablero);
                    }
                });
            }
        }

        actualizarEstado();
    }

    private void hacerMovimiento(JButton boton, int fila, int col, JButton[][] tablero) {

        boton.setText(jugadorActual);
        boton.setForeground(jugadorActual.equals("X") ? Color.RED : Color.BLUE);
        movimientos++;

        if (verificarGanador(tablero, fila, col)) {
            juegoTerminado = true;
            estadoLabel.setText("¡GANADOR: " + jugadorActual + "!");
            estadoLabel.setForeground(Color.GREEN);
            deshabilitarTablero(tablero);
        }
        else if (movimientos == 9) {
            juegoTerminado = true;
            estadoLabel.setText("¡EMPATE!");
            estadoLabel.setForeground(Color.ORANGE);
        }
        else {
            jugadorActual = jugadorActual.equals("X") ? "O" : "X";
            actualizarEstado();
        }
    }

    private boolean verificarGanador(JButton[][] tablero, int fila, int col) {
        String simbolo = jugadorActual;

        if (tablero[fila][0].getText().equals(simbolo) &&
                tablero[fila][1].getText().equals(simbolo) &&
                tablero[fila][2].getText().equals(simbolo)) {
            return true;
        }

        if (tablero[0][col].getText().equals(simbolo) &&
                tablero[1][col].getText().equals(simbolo) &&
                tablero[2][col].getText().equals(simbolo)) {
            return true;
        }

        if (fila == col) {
            if (tablero[0][0].getText().equals(simbolo) &&
                    tablero[1][1].getText().equals(simbolo) &&
                    tablero[2][2].getText().equals(simbolo)) {
                return true;
            }
        }

        if (fila + col == 2) {
            if (tablero[0][2].getText().equals(simbolo) &&
                    tablero[1][1].getText().equals(simbolo) &&
                    tablero[2][0].getText().equals(simbolo)) {
                return true;
            }
        }

        return false;
    }

    private void deshabilitarTablero(JButton[][] tablero) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j].setEnabled(false);
            }
        }
    }

    private void actualizarEstado() {
        estadoLabel.setText("TRES EN RAYA - Turno: " + jugadorActual);
        estadoLabel.setForeground(jugadorActual.equals("X") ? Color.RED : Color.BLUE);
    }

    public void mostrarVentana() {
        JFrame frame = new JFrame("Tres en Raya");
        frame.setContentPane(panelJuego);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void volverAlMenu() {
        JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(panelJuego);
        frame.dispose();
        new MenuPrincipal().mostrarVentana();
    }
}