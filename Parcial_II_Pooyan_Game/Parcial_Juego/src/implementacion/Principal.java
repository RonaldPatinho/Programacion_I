package implementacion;

import gui.PanelBasico;
import javax.swing.*;
import javax.swing.JFrame;


/**Clase Principal para la ejecucion del codigo**/
public class Principal {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Juego Parcial 2");
        PanelBasico panelJuego = new PanelBasico();
        
        frame.add(panelJuego);
        
        frame.setSize(266, 218);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);

        panelJuego.iniciarJuego();
    }
}
