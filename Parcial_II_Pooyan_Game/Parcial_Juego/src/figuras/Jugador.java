package figuras;

import java.awt.*;
import javax.swing.ImageIcon;

/**Clase para la declaracion del personaje, su posicion y velocidad**/
public class Jugador {
    private int x, y;
    private final int velocidadPersonaje = 5;

    /**Constructor para la posicion del Personaje**/
    public Jugador() {
        this.x = 206;
        this.y = 40;
    }
    
    /**Metodo draw que dibuja al personaje en el panel**/
    public void drawPersonaje(Graphics g) {
        ImageIcon personajeIcon = new ImageIcon(getClass().getResource("/imagenes/personaje.png"));
        
        g.drawImage(personajeIcon.getImage(), x, y, null);
    }

    /**Metodos de subir y bajar para el eje Y**/
    public void subir() {
        if (y - velocidadPersonaje >= 0) y -= velocidadPersonaje;
    }
    public void bajar() {
        if (y + velocidadPersonaje + 11 <= 180) y += velocidadPersonaje;
    }
    
    /**Constructor de la flecha al disparar segun la posición del personaje**/
    public Flecha disparar() {
        
        return new Flecha(x - 15, y + 5);
    }
}