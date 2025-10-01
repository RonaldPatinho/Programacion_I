package gui;

import figuras.Jugador;
import figuras.Flecha;
import figuras.Globo;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Timer;
import java.util.Random;

/**Clase PanelBasico para la interfaz grafica, declara el ActionListener y las teclas presionadas**/
public class PanelBasico extends JPanel implements ActionListener, KeyListener {
     
    private Jugador personaje;
    private Globo[] globos;
    private Flecha flecha;
    private boolean finDelJuego;
    private Random random;
    private int puntuacion;
    
    private Timer tiempoComienza;  
    private int tiempoAcaba;
    private Timer frameTimer;
    private int bonusTimer;
    private int globoTimer;
    
    /**Constructor que inicializa los difentes temporizadores**/
    public PanelBasico() {
        this.frameTimer = new Timer(1000 / 60, this);
        this.tiempoComienza = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tiempoAcaba--;
                if (tiempoAcaba <= 0) {
                    finDelJuego = true;
                    frameTimer.stop();
                    tiempoComienza.stop();
                    
                     /**Emite el mensaje de ganada o perdida segun la puntuacion**/
                    if (puntuacion < 2000) {
                    JOptionPane.showMessageDialog(null, "PERDISTE.\nPuntos: " + puntuacion);
                    } else {
                    JOptionPane.showMessageDialog(null, "GANASTE.\nPuntos: " + puntuacion);
                    }
                   
                }
            }
        });
        this.puntuacion = 0;
        /**Declaracion para la gestion del tiempo en dos minutos**/
        this.tiempoAcaba = 120;
        this.personaje = new Jugador();
        this.globos = new Globo[3];
        this.flecha = null;
        this.finDelJuego = false;
        this.random = new Random();
        this.bonusTimer = 25 * 60;
        this.globoTimer = 10;

        addKeyListener(this);
        setFocusable(true);
    }
    
    /**Metodo que inicia la ejecucion del juego**/
    public void iniciarJuego() {
        frameTimer.start();
        tiempoComienza.start();
    }
    
    /**Metodo paintComponent que dibuja los diferentes elementos en el panel**/
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawFondo(g);
        personaje.drawPersonaje(g);
        for (Globo varGlobo : globos) {
            if (varGlobo != null) {
                varGlobo.drawGlobo(g);
            }
        }
        if (flecha != null) {
            flecha.drawFlecha(g);
        }
        visualizarTexto(g);
    }
    /**Metodo drawFondo que dibuja el fondo del juego en el panel**/
    private void drawFondo(Graphics g) {
        ImageIcon backgroundIcon = new ImageIcon(getClass().getResource("/imagenes/escenario.png"));
        g.drawImage(backgroundIcon.getImage(), 0, 0, null);
    }
    
    /**Metodo visualizarTexto que dibuja string en el panel**/
    private void visualizarTexto(Graphics g) {
        g.setColor(Color.WHITE);
        g.drawString("Puntos: " + puntuacion, 10, 18);
        /**Dibuja la gestion del tiempo de 2:00 minutos a 0:00**/
        g.drawString("Tiempo: " + tiempoAcaba / 60 + ":" + (tiempoAcaba % 60 < 10 ? "0" : "") + tiempoAcaba % 60, 172, 18);
    }

    /**Metodo actionPerfomed que recibe informacion sobre la flecha y colisiones**/
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!finDelJuego) {
            if (flecha != null) {
                flecha.actFlecha();
                if (flecha.getX() < 0) {
                    flecha = null;
                }
                chequeoColisiones();
            }
            /**Temporizador regular para los globos de otros colores**/
            globoTimer--;
            if (globoTimer <= 0) {
                generacionGlobos();
                
                globoTimer = 10;
            }
            
            /**Temporizador regular para los globos de otros colores**/
            bonusTimer--;
            if (bonusTimer <= 0) {
                generacionBonusGloboNaranja();
               
                bonusTimer = 25 * 60;
            }

            actGlobos();
            repaint();
        }
    }

    private void generacionGlobos() {
        /**Vector que guarda la posicion de las culumnas para generar los otros tres globos**/
        int[] columnas = {40, 90, 140};
        for (int i = 0; i < globos.length; i++) {
            if (globos[i] == null) {
                int columnaIndex = random.nextInt(columnas.length);
                int columnaX = columnas[columnaIndex];
                /**Objeto Random que inicializa los globos entre 1 y 3**/
                int globoColor = random.nextInt(3) + 1;
                
                globos[i] = new Globo(columnaX, 0, globoColor);
                break;
            }
        }
    }

    private void generacionBonusGloboNaranja() {
        /**Vector que guarda la posicion de las culumnas para generar el globo naranja**/
        int[] columnas = {40, 90, 140};

        /**Genera el globo naranja en una columna aleatoria**/
        int columnaIndex = random.nextInt(columnas.length);
        int columnaX = columnas[columnaIndex];

        for (int i = 0; i < globos.length; i++) {
            if (globos[i] == null) {
                globos[i] = new Globo(columnaX, 0, 4); 
                return;
            }
        }

        /**Controla la generacion en las columnas para no saturarlas con globos**/
        int reemplazarIndex = random.nextInt(globos.length);
        globos[reemplazarIndex] = new Globo(columnaX, 0, 4);  // Globo Naranja
    }
    
    /**Metodo que verifica la posicion de los globos y al hacer colision fuera del panel**/
    private void actGlobos() {
        for (int i = 0; i < globos.length; i++) {
            if (globos[i] != null) {
                globos[i].actGlobo();
                if (globos[i].getY() > getHeight()) {
                    globos[i] = null;
                }
            }
        }
    }
    
    /**Metodo que verifica la colision de la flecha con un globo o fuera del panel**/
    private void chequeoColisiones() {
        for (int i = 0; i < globos.length; i++) {
            if (globos[i] != null && flecha != null && flecha.colisionaCon(globos[i])) {
                puntuacion += globos[i].getPuntos();
                globos[i] = null;
                flecha = null;
                break;
            }
        }
    }
    
    /**Metodo que recibe las teclas presionadas por el jugador**/
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                personaje.subir();
                break;
            case KeyEvent.VK_DOWN:
                personaje.bajar();
                break;
            case KeyEvent.VK_ENTER:  
                if (flecha == null) {
                    flecha = personaje.disparar();
                }
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}