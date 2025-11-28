package uniandes.dpoo.swing.interfaz.agregar;


import java.awt.GridLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class PanelEditarRestaurante extends JPanel
{
    /**
     * El campo para que el usuario ingrese el nombre del restaurante
     */
    private JTextField txtNombre;

    /**
     * Un selector (JComboBox) para que el usuario seleccione la calificación (1 a 5) del restaurante
     */
    private JComboBox<String> cbbCalificacion;

    /**
     * Un selector (JComboBox) para que el usuario indique si ya visitó el restaurante o no
     */
    private JComboBox<String> cbbVisitado;

    public PanelEditarRestaurante( )
    {
        // Crea el campo para el nombre con una etiqueta al frente
        txtNombre = new JTextField( 15 );

        // Crea el selector para la calificación con una etiqueta al frente
        String[] calificaciones = new String[]{ "1", "2", "3", "4", "5" };
        cbbCalificacion = new JComboBox<String>( calificaciones );

        // Crea el selector para indicar si ya ha sido visitado, con una etiqueta al frente
        String[] opciones = new String[]{ "Si", "No" };
        cbbVisitado = new JComboBox<String>( opciones );

        // Agregar todos los elementos al panel
        setLayout( new GridLayout( 3, 2 ) );
        add( new JLabel( "Nombre:" ) );
        add( txtNombre );
        add( new JLabel( "Calificación:" ) );
        add( cbbCalificacion );
        add( new JLabel( "Visitado:" ) );
        add( cbbVisitado );

    }

    /**
     * Indica si en el selector se seleccionó la opción que dice que el restaurante fue visitado
     * @return
     */
    public boolean getVisitado( )
    {
        String sel = ( String )cbbVisitado.getSelectedItem( );
        return "Si".equals( sel );
    }

    /**
     * Indica la calificación marcada en el selector
     * @return
     */
    public int getCalificacion( )
    {
        String calif = ( String )cbbCalificacion.getSelectedItem( );
        return Integer.parseInt( calif );
    }

    /**
     * Indica el nombre digitado para el restaurante
     * @return
     */
    public String getNombre( )
    {
        return txtNombre.getText( );
    }
}