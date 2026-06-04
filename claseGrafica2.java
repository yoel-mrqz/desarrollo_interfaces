import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class claseGrafica2 {

    public static void main(String[] args) {

        //Construir objeto de tipo JFrame
        JFrame frame = new JFrame("Mi primera ventana");

        //Establecer tamaño del frame
        frame.setSize(500,500);

        //Hacer visible el frame
        frame.setVisible(true);

        //Crear un panel en el frame
        JPanel panel = new JPanel();

        //Creamos boton Saludar
        JButton buttonSaludar = new JButton("Saludar");
        //Añadimos boton al panel
        panel.add(buttonSaludar);

        //Creamos boton Salir
        JButton buttonSalir = new JButton("Salir");
        //Añadimos boton al panel
        panel.add(buttonSalir);

        //Añadimos panel al frame
        frame.add(panel);

    }

}