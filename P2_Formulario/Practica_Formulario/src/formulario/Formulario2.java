package formulario;
import javax.swing.*;
import java.awt.*;

public class Formulario2 extends JPanel {
    private JTextField nombreField;
    private JTextField apellidoField;
    private JTextField cedulaField;
    private JTextField edadField;
    private JTextField emailField;
    private JTextField direccionField;
    private JComboBox<String> nacionalidadChoice;
    private JComboBox<String> tipoSangreChoice;

    public Formulario2(String nombre, String email) {
        setLayout(null);

        /**Creacion del Label para el segundo Formulario**/
        JLabel label = new JLabel("FORMULARIO", JLabel.CENTER);
        label.setForeground(Color.RED);
        label.setFont(new Font("Arial", Font.BOLD, 36));
        label.setBounds(40, 15, 400, 40);
        add(label);

        JLabel nombreLabel = new JLabel("Nombre:");
        nombreLabel.setBounds(95, 60, 80, 20);
        add(nombreLabel);
        
        nombreField = new JTextField(nombre, 20);
        nombreField.setBounds(160, 60, 200, 20);
        add(nombreField);

        JLabel apellidoLabel = new JLabel("Apellido:");
        apellidoLabel.setBounds(95, 95, 80, 20);
        add(apellidoLabel);

        apellidoField = new JTextField(20);
        apellidoField.setBounds(160, 95, 200, 20);
        add(apellidoField);

        JLabel cedulaLabel = new JLabel("Cédula:");
        cedulaLabel.setBounds(95, 130, 80, 20);
        add(cedulaLabel);

        cedulaField = new JTextField(20);
        cedulaField.setBounds(160, 130, 200, 20);
        add(cedulaField);

        JLabel edadLabel = new JLabel("Edad:");
        edadLabel.setBounds(95, 165, 80, 20);
        add(edadLabel);

        edadField = new JTextField(20);
        edadField.setBounds(160, 165, 200, 20);
        add(edadField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(95, 200, 80, 20);
        add(emailLabel);

        emailField = new JTextField(email, 20);
        emailField.setBounds(160, 200, 200, 20);
        add(emailField);

        JLabel direccionLabel = new JLabel("Dirección:");
        direccionLabel.setBounds(95, 235, 80, 20);
        add(direccionLabel);

        direccionField = new JTextField(20);
        direccionField.setBounds(160, 235, 200, 20);
        add(direccionField);

        JLabel nacionalidadLabel = new JLabel("Nacionalidad:");
        nacionalidadLabel.setBounds(95, 270, 100, 20);
        add(nacionalidadLabel);
        
        /**Creacion del vector y JComboBox para escoger la nacionalidad**/
        String[] nacionalidades = {"Seleccionar","Venezolana","Colombiana",
                "Argentina","Ecuatoriana","Peruana","Española","Uruguaya","Canadiense"};
        nacionalidadChoice = new JComboBox<>(nacionalidades);
        nacionalidadChoice.setBounds(190, 270, 170, 20);
        add(nacionalidadChoice);

        JLabel tipoSangreLabel = new JLabel("Tipo de Sangre:");
        tipoSangreLabel.setBounds(95, 305, 100, 20);
        add(tipoSangreLabel);

        String[] tiposSangre = {"Seleccionar","O+","O-","A+","A-",
                    "B+","B-","AB+","AB-"};
        tipoSangreChoice = new JComboBox<>(tiposSangre);
        tipoSangreChoice.setBounds(190, 305, 170, 20);
        add(tipoSangreChoice);
    }

    /**Metodos para obtener los datos**/
    public String getNombre() {
        return nombreField.getText();
    }

    public String getApellido() {
        return apellidoField.getText();
    }

    public String getCedula() {
        return cedulaField.getText();
    }

    public String getEdad() {
        return edadField.getText();
    }

    public String getEmail() {
        return emailField.getText();
    }

    public String getDireccion() {
        return direccionField.getText();
    }

    public String getNacionalidad() {
        return (String) nacionalidadChoice.getSelectedItem();
    }

    public String getTipoSangre() {
        return (String) tipoSangreChoice.getSelectedItem();
    }
}



