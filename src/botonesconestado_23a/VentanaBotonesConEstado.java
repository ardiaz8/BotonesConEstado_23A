package botonesconestado_23a;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.EOFException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButton;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JSlider;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 * 
 * Opciones de la barra del menú de la ventana (JMenuBar)
 * 
 * Archivo (JMenu)
 *      Acerca de Botones con estado (JMenuItem)
 *      ----------------------------
 *      Salir (JMenuItem)
 * 
 * Fuente (JMenu)
 *      Serif (JRadioButtonMenuItem)
 *      Sans Serif (JRadioButtonMenuItem)
 *      -----------
 *      Negrita (JCheckBoxMenuItem)
 *      Cursiva (JCheckBoxMenuItem)
 */

public class VentanaBotonesConEstado extends JFrame {
    // Campos
    private JMenuBar barraMenus;
    private JMenu menuArchivo;
    private JMenuItem itemAcercaDe;
    private JMenuItem itemSalir;
    private JMenu menuFuente;
    private JRadioButtonMenuItem itemSerif;
    private JRadioButtonMenuItem itemSansSerif;
    private ButtonGroup grupoItemsRadio;
    private JCheckBoxMenuItem itemNegrita;
    private JCheckBoxMenuItem itemCursiva;
    
    private JPopupMenu menuContextual;
    private JRadioButtonMenuItem[] itemsColores;
    private Color[] colores = {Color.black, Color.red, Color.blue, Color.green,
        Color.cyan, Color.pink};
    private ButtonGroup grupoColores;
    
    private JLabel jlblTexto;
    private JPanel jpnlBotonesRadio; // Rojo
    private JRadioButton jrbSerif;
    private JRadioButton jrbSansSerif;
    private ButtonGroup grupoRadio;
    private JPanel jpnlCajasSeleccion; // Amarillo
    private JCheckBox jcxNegrita;
    private JCheckBox jcxCursiva;
    
    private JPanel jpnlPanelesBotones; // Verde
    private JPanel jpnlPanelDeslizador; // 
    
    // Para los paneles de los botones y el panel del deslizador
    private JPanel jpnlPaneles; 
    
//    // Campos para la fuente de la etiqueta
//    private String nombreFuente; // Serif o SansSerif
//    private int estiloFuente; // Negrita, cursiva, ambas o ninguna
//    private int tamFuente; // Tamaño de la fuente
    
    // Campo para el deslizador
    private JSlider jslTamFuente;
    
    // Objeto de la configuracion
    private Configuracion conf;
    
    // Nombre del archivo de la configuracion
    private static final String nombreArchConf = "botones.conf";
    
    // Constructor
    public VentanaBotonesConEstado() {
        super("Botones con estado");
        
        // Recuperar objeto de configuración
        //conf = new Configuracion(); // Valores por omisión
        recuperarObjetosBin();
        
        // Nombres de los colores para el menú contextual
        String[] nombresColores = {"Negro", "Rojo", "Azul", "Verde", 
            "Azul claro", "Rosa"};
        
//        // Valores por omisión de la fuente de la etiqueta
//        nombreFuente = Font.SERIF; // "Serif"
//        estiloFuente = Font.PLAIN;
//        tamFuente = 50;

//        // Obtener dimensiones de la pantalla
//        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
//        double anchoPantalla = screenSize.getWidth();
//        double altoPantalla = screenSize.getHeight();
//        
//        // Dimensiones de la ventana
//        int anchoVentana = 400;
//        int altoVentana = 400;
//        
//        // Calcular posición de la ventana para que quede centrada en la pantalla
//        int x = (int)(anchoPantalla / 2) -  (anchoVentana / 2);
//        int y = (int)(altoPantalla / 2) - (altoVentana / 2);
        
        
        
        this.setBounds(conf.getPosX(), conf.getPosY(), 
                conf.getAnchoVentana(), conf.getAltoVentana());
        
        // Administrador de esquemas por omisión
        this.setLayout(new BorderLayout());
        
        // Crear etiqueta
        jlblTexto = new JLabel("CUCEA", SwingConstants.CENTER);
        // Establecer fuente de la etiqueta
        jlblTexto.setFont(new Font(conf.getNombreFuente(), 
                conf.getEstiloFuente(), conf.getTamFuente()));
        
        // Agregar etiqueta a la región central del BorderLayout
        this.add(jlblTexto, BorderLayout.CENTER);
        
        // Crear botones de radio
        jrbSerif = new JRadioButton("Serif", 
                conf.getNombreFuente().equals(Font.SERIF));
        jrbSansSerif = new JRadioButton("Sans Serif",
                conf.getNombreFuente().equals(Font.SANS_SERIF));
        
        // Crear objeto para agrupar botones de radio y agregarlos al mismo
        grupoRadio = new ButtonGroup();
        grupoRadio.add(jrbSerif);
        grupoRadio.add(jrbSansSerif);
        
        // Crear panel para los botones de radio y agregarlos al mismo
        jpnlBotonesRadio = new JPanel(new GridLayout(2,1));
        jpnlBotonesRadio.add(jrbSerif);
        jpnlBotonesRadio.add(jrbSansSerif);
        
        //jpnlBotonesRadio.setBackground(Color.red);
        
        // Agregar borde a panel de botones de radio
        jpnlBotonesRadio.setBorder(BorderFactory.createTitledBorder("Fuente"));
        
                      
        // Crear panel de botones
        jpnlPanelesBotones = new JPanel(new GridLayout(1,2));
        // Agregar panel de botones de radio
        jpnlPanelesBotones.add(jpnlBotonesRadio);
        // TODO Agregar panel de cajas de selección
        
        // Crear panel de paneles
        jpnlPaneles = new JPanel(new GridLayout(2,1));
        jpnlPaneles.add(jpnlPanelesBotones);
        
        // Crear cajas de selección
        jcxNegrita = new JCheckBox("Negrita",
            ((conf.getEstiloFuente() & Font.BOLD) == Font.BOLD));
        jcxCursiva = new JCheckBox("Cursiva",
            ((conf.getEstiloFuente() & Font.ITALIC) == Font.ITALIC));
        
        // Crear panel de las cajas de selección y agregarlas
        jpnlCajasSeleccion = new JPanel(new GridLayout(2,1));
        jpnlCajasSeleccion.add(jcxNegrita);
        jpnlCajasSeleccion.add(jcxCursiva);
        
        //jpnlCajasSeleccion.setBackground(Color.yellow);
        
        // Agregar borde a panel de las cajas de selección
        jpnlCajasSeleccion.setBorder(BorderFactory.createTitledBorder("Estilo"));
        
        
        // Agregar panel de las cajas de selección al panel de botones
        jpnlPanelesBotones.add(jpnlCajasSeleccion); // <------------  CORREGIDO
        
        // Paso 2 (gestión de eventos de botones de radio)
        GestionBotonesRadio gbr = new GestionBotonesRadio();
        
        // Paso 3 (gestión de eventos de botones de radio)
        jrbSerif.addItemListener(gbr);
        jrbSansSerif.addItemListener(gbr);
        
        // Paso 2 (gestión de eventos de las cajas de selección)
        GestionCajasSeleccion gcs = new GestionCajasSeleccion();
        
        // Paso 3 (gestión de eventos de las cajas de selección)
        jcxNegrita.addItemListener(gcs);
        jcxCursiva.addItemListener(gcs);
        
        // Crear deslizador
        jslTamFuente = new JSlider(0, 100, conf.getTamFuente());
        
        // Establecer propiedades del deslizador
        jslTamFuente.setMajorTickSpacing(10);
        jslTamFuente.setMinorTickSpacing(5);
        jslTamFuente.setPaintTicks(true);
        jslTamFuente.setPaintLabels(true);
        
        // Gestion de eventos del deslizador
        jslTamFuente.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                // Obtener valor del deslizador para el tamaño de la fuente
                conf.setTamFuente(jslTamFuente.getValue());
                // Cambiar la fuente de la etiqueta
                jlblTexto.setFont(new Font(conf.getNombreFuente(), 
                        conf.getEstiloFuente(), conf.getTamFuente()));
            }
        });
        
        // Crear panel para el deslizador
        jpnlPanelDeslizador = new JPanel(new BorderLayout());
        //jpnlPanelDeslizador.setBackground(Color.blue);
        
       // Agregar borde a panel del deslizador
        jpnlPanelDeslizador.setBorder(BorderFactory.createTitledBorder("Tamaño"));
        
        
        // Agregar deslizador a su panel
        jpnlPanelDeslizador.add(jslTamFuente);

        // Agregar panel del deslizador
        jpnlPaneles.add(jpnlPanelDeslizador);
        
        this.getContentPane().add(jpnlPaneles, BorderLayout.SOUTH);
        
        jpnlPaneles.setBackground(Color.green);

        
        /************** MENÚ ****************/
        
        // Crear elementos del menú "Archivo"
        itemAcercaDe = new JMenuItem("Acerca de Botones con estado");
        itemSalir = new JMenuItem("Salir");
        
        // Crear menú "Archivo" y agregar los elementos
        menuArchivo = new JMenu("Archivo");
        menuArchivo.add(itemAcercaDe);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);
        
        // Crear elementos del menú "Fuente"
        itemSerif = new JRadioButtonMenuItem("Serif", 
                conf.getNombreFuente().equals(Font.SERIF));
        itemSansSerif = new JRadioButtonMenuItem("Sans Serif",
                conf.getNombreFuente().equals(Font.SANS_SERIF));
        grupoItemsRadio = new ButtonGroup();
        grupoItemsRadio.add(itemSerif);
        grupoItemsRadio.add(itemSansSerif);
        itemNegrita = new JCheckBoxMenuItem("Negrita",
            ((conf.getEstiloFuente() & Font.BOLD) == Font.BOLD));
        itemCursiva = new JCheckBoxMenuItem("Cursiva",
            ((conf.getEstiloFuente() & Font.ITALIC) == Font.ITALIC));
       
        // Crear menú "Fuente" y agregar los elementos
        menuFuente = new JMenu("Fuente");
        menuFuente.add(itemSerif);
        menuFuente.add(itemSansSerif);
        menuFuente.addSeparator();
        menuFuente.add(itemNegrita);
        menuFuente.add(itemCursiva);
        
        // Crear barra de menús
        barraMenus = new JMenuBar();
        
        // Agregar los menús a la barra
        barraMenus.add(menuArchivo); // Menú "Archivo"
        barraMenus.add(menuFuente); // Menú "Fuente"
      
        // Colocar la barra de menús en la ventana
        this.setJMenuBar(barraMenus);
        
        // Gestión de eventos de los elementos del menú
        
        itemAcercaDe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                        VentanaBotonesConEstado.this, // Ventana madre
                        "Botones con Estado\nCUCEA\n" +
                            "Universidad de Guadalajara\n2023", // Mensaje
                        "Acerca de Botones con Estado", // Título
                        JOptionPane.PLAIN_MESSAGE, // Tipo de mensaje
                        new ImageIcon("logo_udg.png")  // Imagen
                );
            }
        });
        
        itemSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // 0 = Finalización sin error
            }
        });
        
        // Paso 2 (gestión de eventos de botones de radio)
        GestionItemsBotonesRadio gibr = new GestionItemsBotonesRadio();
        
        // Paso 3 (gestión de eventos de botones de radio)
        itemSerif.addItemListener(gibr);
        itemSansSerif.addItemListener(gibr);
        
        // Paso 2 (gestión de eventos de las cajas de selección)
        GestionItemsCajasSeleccion gics = new GestionItemsCajasSeleccion();
        
        // Paso 3 (gestión de eventos de las cajas de selección)
        itemNegrita.addItemListener(gics);
        itemCursiva.addItemListener(gics);
        
        /******************* Menú contextual (Popup Menu) **************/
        
        // Crear el objeto de escucha para los elementos del menú contextual
        GestionMenuContextual gmc = new GestionMenuContextual();
        
        // Crear objeto del menú contextual
        menuContextual = new JPopupMenu();
        
        // Crear arreglo de elementos de tipo botones de radio
        itemsColores = new JRadioButtonMenuItem[colores.length];
        
        // Crear grupo de elementos
        grupoColores = new ButtonGroup();
        
        // Crear menú contextual
        for(int i=0; i<itemsColores.length; ++i) {
            // Crear elemento de tipo boton de radio
            itemsColores[i] = new JRadioButtonMenuItem(nombresColores[i]);
            // Agregar al grupo
            grupoColores.add(itemsColores[i]);
            // Agregar al menú contextual
            menuContextual.add(itemsColores[i]);
            // Ligar al objeto de escucha
            itemsColores[i].addItemListener(gmc);
        }
        
        // Seleccionar por código el primer elemento (negro)
        //itemsColores[0].setSelected(true);
        
        // Seleccionar por código el color guardado en el objeto de
        // configuración
        for(int i=0; i<colores.length; ++i) {
            if(conf.getColorTexto().equals(colores[i])) {
                // Cambiar color a la etiqueta
                jlblTexto.setForeground(colores[i]);
                // Actualizamos la selección en el menú contextual
                itemsColores[i].setSelected(true);
            }
        }
        
        // Agregar objeto de escucha sobre la ventana
        this.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            }

            @Override
            public void mousePressed(MouseEvent e) {
                verificarInvocacionMenu(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                verificarInvocacionMenu(e);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            }

            @Override
            public void mouseExited(MouseEvent e) {
            }
            
            private void verificarInvocacionMenu(MouseEvent e) {
                if(e.isPopupTrigger()) {
                    menuContextual.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });
        
        // Dejar listo un hilo de ejecución que ejecuta instrucciones
        // justo antes de cerrar la JVM (máquina virtual de java)
        Runtime.getRuntime().addShutdownHook(new Thread() {
            @Override
            public void run() {
                guardarObjetosBin();
            }
        });
                                            
        this.setVisible(true);
        
    } // Fin de constructor
    
    // Paso 1 (gestión de eventos de botones de radio)
    private class GestionBotonesRadio implements ItemListener {

        @Override
        public void itemStateChanged(ItemEvent e) {
            // Verificar cuál de los dos botones de radio se seleccionó
            if(jrbSerif.isSelected()) {
                conf.setNombreFuente(Font.SERIF);
                itemSerif.setSelected(true);
            } else if(jrbSansSerif.isSelected()) {
                conf.setNombreFuente(Font.SANS_SERIF);
                itemSansSerif.setSelected(true);
            }
            
            // Establecer nueva fuente de la etiqueta
            jlblTexto.setFont(new Font(conf.getNombreFuente(), 
                    conf.getEstiloFuente(), conf.getTamFuente()));
        }
        
    }
    
    // Paso 1 (gestión de eventos de las cajas de selección)
    private class GestionCajasSeleccion implements ItemListener {

        @Override
        public void itemStateChanged(ItemEvent e) {
            // Verificar la combinación de selecciones de las cajas
            if(jcxNegrita.isSelected() && jcxCursiva.isSelected()) { // Ambas
                conf.setEstiloFuente(Font.BOLD + Font.ITALIC);
                itemNegrita.setSelected(true);
                itemCursiva.setSelected(true);
            } else if(jcxNegrita.isSelected()) { // Sólo negrita
                conf.setEstiloFuente(Font.BOLD);
                itemNegrita.setSelected(true);
                itemCursiva.setSelected(false);
           } else if(jcxCursiva.isSelected()) { // Sólo cursiva
                conf.setEstiloFuente(Font.ITALIC);
                itemNegrita.setSelected(false);
                itemCursiva.setSelected(true);
          } else { // Ninguna de las dos está seleccionada
                conf.setEstiloFuente(Font.PLAIN);
                itemNegrita.setSelected(false);
                itemCursiva.setSelected(false);
           }

            // Establecer nueva fuente de la etiqueta
            jlblTexto.setFont(new Font(conf.getNombreFuente(), 
                        conf.getEstiloFuente(), conf.getTamFuente()));
        }
 
        
    }

   // Paso 1 (gestión de eventos de botones de radio)
    private class GestionItemsBotonesRadio implements ItemListener {

        @Override
        public void itemStateChanged(ItemEvent e) {
            // Verificar cuál de los dos botones de radio se seleccionó
            if(itemSerif.isSelected()) {
                conf.setNombreFuente(Font.SERIF);
                jrbSerif.setSelected(true);
            } else if(itemSansSerif.isSelected()) {
                conf.setNombreFuente(Font.SANS_SERIF);
                jrbSansSerif.setSelected(true);
            }
            
            // Establecer nueva fuente de la etiqueta
            jlblTexto.setFont(new Font(conf.getNombreFuente(), 
                    conf.getEstiloFuente(), conf.getTamFuente()));
        }
        
    }
    
    // Paso 1 (gestión de eventos de las cajas de selección)
    private class GestionItemsCajasSeleccion implements ItemListener {

        @Override
        public void itemStateChanged(ItemEvent e) {
            // Verificar la combinación de selecciones de las cajas
            if(itemNegrita.isSelected() && itemCursiva.isSelected()) { // Ambas
                conf.setEstiloFuente(Font.BOLD + Font.ITALIC);
                jcxNegrita.setSelected(true);
                jcxCursiva.setSelected(true);
            } else if(itemNegrita.isSelected()) { // Sólo negrita
                conf.setEstiloFuente(Font.BOLD);
                jcxNegrita.setSelected(true);
                jcxCursiva.setSelected(false);
           } else if(itemCursiva.isSelected()) { // Sólo cursiva
                conf.setEstiloFuente(Font.ITALIC);
                jcxNegrita.setSelected(false);
                jcxCursiva.setSelected(true);
          } else { // Ninguna de las dos está seleccionada
                conf.setEstiloFuente(Font.PLAIN);
                jcxNegrita.setSelected(false);
                jcxCursiva.setSelected(false);
           }

            // Establecer nueva fuente de la etiqueta
            jlblTexto.setFont(new Font(conf.getNombreFuente(), 
                    conf.getEstiloFuente(), conf.getTamFuente()));
        }
    }
    
    // Paso 1 (gestión eventos del menú contextual)
    private class GestionMenuContextual implements ItemListener {

        @Override
        public void itemStateChanged(ItemEvent e) {
            // Obtener referencia del elemento seleccionado
            Object sel = e.getSource();
            
            // Verificar cuál fue el elemento seleccionado
            for(int i=0; i<itemsColores.length; ++i) {
                if(sel == itemsColores[i]) {
                    // Cambiar color a la etiqueta al i-ésimo color
                    jlblTexto.setForeground(colores[i]);
                    conf.setColorTexto(colores[i]); // <----------- AGREGAR
                    return;
                }
            }
            
        }
        
    }
    
    /**
     * Método que guarda el objeto de configuración
     * en un archivo binario.
     */
    private void guardarObjetosBin() {

        try(ObjectOutputStream salidaArchBin = new ObjectOutputStream(
                Files.newOutputStream(Paths.get(nombreArchConf)))) {
            
            // Actualizar valores de tamaño y posición de la ventana
            conf.setAnchoVentana(this.getWidth());
            conf.setAltoVentana(this.getHeight());
            conf.setPosX(this.getX());
            conf.setPosY(this.getY());
            
            // Guardar en archivo el objeto de configuración
            salidaArchBin.writeObject(conf);
            
        } catch(Exception e) {
            System.err.println("Error al escribir en archivo.");
        }
    }
    
    /**
     * Método para recuperar el objeto serializado de configuración 
     * del archivo binario.
     */
    private void recuperarObjetosBin() {
        // Usar valores de configuración por omisión
        conf = new Configuracion();
         
        // Verificar si existe el archivo de configuración
        Path ruta = Paths.get(nombreArchConf);
        
        if(Files.exists(ruta)) {
            try(ObjectInputStream entradaArchBin = new ObjectInputStream(
                    Files.newInputStream(ruta))) {
                // Recuperar objeto de configuración del archivo
                conf = (Configuracion)entradaArchBin.readObject();
            } catch(Exception e) {
                System.err.println("Error al leer archivo.");
            }
        } 
    }
    
    
} // Fin de clase externa
