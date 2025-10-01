package figuras;

import java.awt.*;
import javax.swing.ImageIcon;

/**Clase para la declaracion de la flecha, su posicion y velocidad**/
public class Flecha {
    private int x, y;
    private final int velocidadFlecha = 7;

    public Flecha(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**Metodo que determina direccion del disparo de la flecha: Izquierda**/
    public void actFlecha() {
        x -= velocidadFlecha;
    }
    
    /**Metodo draw que dibuja la flecha en el panel**/
    public void drawFlecha(Graphics g) {
        ImageIcon flechaIcon = new ImageIcon(getClass().getResource("/imagenes/flecha.png"));
        g.drawImage(flechaIcon.getImage(), x, y, null);
    }
    
    /**Metodo que verifica el choque de la flecha con un globo**/
    public boolean colisionaCon(Globo varGlobo) {
        return new Rectangle(x, y, 15, 6).intersects(new Rectangle(varGlobo.getX(), varGlobo.getY(), 16, 24));
    }

    public int getX() {
    return x;
    }
}


