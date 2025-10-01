package formulario;

import javax.swing.*;
import java.awt.*;

public class Formulario3 extends JPanel {
    private DefaultListModel<String> modelIzquierda;
    private DefaultListModel<String> modelDerecha;
    private JList<String> listaIzquierda;
    private JList<String> listaDerecha;

    public Formulario3() {
        setLayout(null);

        /**Creacion del Label para la segunda pestana**/
        JLabel label = new JLabel("EVENTOS A PARTICIPAR", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        label.setBounds(95, 10, 300, 30); 
        add(label);

        /**Cargador de la imagen**/
        ImageIcon imageIcon = new ImageIcon(getClass().getResource("/imagenes/personas.jpg"));
        /**Escala la imagen**/
        Image image = imageIcon.getImage().getScaledInstance(400, 180, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(image);

        /**Creacion del Label para mostrar la imagen**/
        JLabel imageLabel = new JLabel(scaledIcon);
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setBounds(50, 50, 400, 180);
        add(imageLabel);

        /**Lista de Eventos a Seleccionar**/
        modelIzquierda = new DefaultListModel<>();
        modelIzquierda.addElement("Ciclismo");
        modelIzquierda.addElement("Motociclismo");
        modelIzquierda.addElement("Carreras");
        modelIzquierda.addElement("Animación");
        modelIzquierda.addElement("Canto");
        modelIzquierda.addElement("Baile");
        modelIzquierda.addElement("Cine");
        modelIzquierda.addElement("Música");
        modelIzquierda.addElement("Caminata");
        modelIzquierda.addElement("Cervezada");
        
        listaIzquierda = new JList<>(modelIzquierda);
        JScrollPane scrollIzquierda = new JScrollPane(listaIzquierda);
        scrollIzquierda.setBounds(50, 250, 150, 130);
        add(scrollIzquierda);

        modelDerecha = new DefaultListModel<>();
        listaDerecha = new JList<>(modelDerecha);
        JScrollPane scrollDerecha = new JScrollPane(listaDerecha);
        scrollDerecha.setBounds(300, 250, 150, 130);
        add(scrollDerecha);

        /**Creacion de botones para agregar y quitar eventos**/
        JButton btnAgregar = new JButton(">>");
        btnAgregar.setBounds(220, 280, 60, 30);
        btnAgregar.addActionListener(e -> {
            int[] indices = listaIzquierda.getSelectedIndices();
            for (int i = indices.length - 1; i >= 0; i--) {
                String evento = modelIzquierda.getElementAt(indices[i]);
                modelDerecha.addElement(evento);
                modelIzquierda.removeElementAt(indices[i]);
            }
        });
        add(btnAgregar);

        JButton btnQuitar = new JButton("<<");
        btnQuitar.setBounds(220, 320, 60, 30);
        btnQuitar.addActionListener(e -> {
            int[] indices = listaDerecha.getSelectedIndices();
            for (int i = indices.length - 1; i >= 0; i--) {
                String evento = modelDerecha.getElementAt(indices[i]);
                modelIzquierda.addElement(evento);
                modelDerecha.removeElementAt(indices[i]);
            }
        });
        add(btnQuitar);
    }

    /**Metodo para obtener los eventos seleccionados**/
    public DefaultListModel<String> getModelDerecha() {
        return modelDerecha;
    }
}
