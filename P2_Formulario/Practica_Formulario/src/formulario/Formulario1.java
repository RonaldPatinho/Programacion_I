package formulario;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Formulario1 extends JFrame {
    private JTextField nombreField;
    private JTextField emailField;
    private JButton inscripcionButton;
    private JButton guardarButton;

    private Formulario2 formulario2;
    private Formulario3 formulario3;

    public Formulario1() {
        setTitle("Practica del Segundo Parcial");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        /**Creacion del Label para el primer Formulario**/
        JLabel label = new JLabel("FORMULARIO", JLabel.CENTER);
        label.setForeground(Color.RED);
        label.setFont(new Font("Arial", Font.BOLD, 36));
        label.setBounds(0, 40, getWidth(), 40);
        add(label);

        /**Creacion del Panel**/
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(10, 80, getWidth() - 20, 300);

        JLabel nombreLabel = new JLabel("Nombre:");
        nombreLabel.setBounds(98, 50, 80, 22);
        panel.add(nombreLabel);

        nombreField = new JTextField(20);
        nombreField.setBounds(170, 50, 200, 22);
        panel.add(nombreField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(98, 95, 80, 22);
        panel.add(emailLabel);

        emailField = new JTextField(20);
        emailField.setBounds(170, 95, 200, 22);
        panel.add(emailField);

        /**Boton Inscripcion para el Primer Formulario**/
        inscripcionButton = new JButton("DE INSCRIPCION");
        inscripcionButton.setBackground(Color.ORANGE);
        inscripcionButton.setForeground(Color.WHITE);
        inscripcionButton.setPreferredSize(new Dimension(150, 30));
        inscripcionButton.setBounds(160, 170, 150, 30);
        panel.add(inscripcionButton);

        add(panel);

        /**Boton Guardar para almacenar los datos suministrados en las pestanas de datos personales y eventos**/
        JPanel guardarPanel = new JPanel();
        guardarPanel.setBounds(0, 460, getWidth(), 60);
        guardarButton = new JButton("GUARDAR DATOS");
        guardarButton.setBackground(Color.ORANGE);
        guardarButton.setForeground(Color.WHITE);
        guardarButton.setPreferredSize(new Dimension(150, 30));
        guardarPanel.add(guardarButton);

        /**Accion que guarda los datos del primer Formulario al presionar el boton**/
        inscripcionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                formulario2 = new Formulario2(nombreField.getText(), emailField.getText());
                formulario3 = new Formulario3();

                /**JTabbedPane para la creacion de las pestanas**/
                JTabbedPane tabbedPane = new JTabbedPane();
                tabbedPane.addTab("Datos Personales", formulario2);
                tabbedPane.addTab("Eventos", formulario3);

                /**Constructor que reemplaza el contenido del Frame con el JTabbedPane**/
                getContentPane().removeAll();
                getContentPane().setLayout(new BorderLayout());
                getContentPane().add(tabbedPane, BorderLayout.CENTER);
                getContentPane().add(guardarPanel, BorderLayout.SOUTH);
                validate();
                repaint();

                /**Metodo que desactiva el boton inscripcion al hacerle clic para evitar cambios*/
                inscripcionButton.setEnabled(false);
            }
        });

        guardarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Guardar los datos ingresados en el formulario 2
                String nombre = formulario2.getNombre();
                String apellido = formulario2.getApellido();
                String cedula = formulario2.getCedula();
                String edad = formulario2.getEdad();
                String email = formulario2.getEmail();
                String direccion = formulario2.getDireccion();
                String nacionalidad = formulario2.getNacionalidad();
                String tipoSangre = formulario2.getTipoSangre();
                
                System.out.println("\n---------------------------");
                
                /**Imprime los datos en la consola de la primera pestana**/
                System.out.println("\nDatos guardados:");
                System.out.println("Nombre: " + nombre);
                System.out.println("Apellido: " + apellido);
                System.out.println("Cedula: " + cedula);
                System.out.println("Edad: " + edad);
                System.out.println("Email: " + email);
                System.out.println("Direccion: " + direccion);
                System.out.println("Nacionalidad: " + nacionalidad);
                System.out.println("Tipo de Sangre: " + tipoSangre);
                
                System.out.println("\n---------------------------");

                /**Imprime los datos en la consola de la segunda pestana**/
                DefaultListModel<String> eventosSeleccionados = formulario3.getModelDerecha();
                System.out.println("\nEventos seleccionados:");
                for (int i = 0; i < eventosSeleccionados.size(); i++) {
                    System.out.println(eventosSeleccionados.getElementAt(i));
                }
            }
        });

        add(guardarPanel);

        setVisible(true);
    }

}