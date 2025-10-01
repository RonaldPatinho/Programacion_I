package figuras;

import java.awt.*;
import javax.swing.ImageIcon;

/**Clase Globo que inicializa diversos atributos tales como su color, posicion y velocidad**/
public class Globo {
    private int x, y;
    private int globoColor;
    private final int velocidadGlobo = 3;
    
    /**Constructor globo para asignarle memoria a los valores en x, y globoColor**/
    public Globo(int x, int y, int globoColor) {
        this.x = x;
        this.y = y;
        this.globoColor = globoColor;
    }
    
    /**Metodo actGlobo para indicar la direccion de la velocidad del globo**/
    public void actGlobo() {
        y += velocidadGlobo;
    }
    
    /**Metodo drawGlobo que dibuja los distintos globos del juego en el panel**/
    public void drawGlobo(Graphics g) {
        ImageIcon globoIcon = new ImageIcon(getClass().getResource("/imagenes/globo" + globoColor + ".png"));
        if (globoIcon.getImage() != null) {
            g.drawImage(globoIcon.getImage(), x, y, null);
        } 
    }

    public int getY() {
        return y;
    }
    
    /**Metodo para obtener las distintas puntuaciones al dispararle a los globos**/
    public int getPuntos() {
        switch (globoColor) {
            //Orden: Amarillo, Verde, Rosado, Naranja
            case 1: return 100;
            case 2: return 200;
            case 3: return 300;
            case 4: return 400;
            default: return 0;
        }
    }

    public int getX() {
        return x;
    }
}
