package botonesconestado_23a;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.io.Serializable;

public class Configuracion implements Serializable {
    // Campos
    
    // estiloFuente guarda la información enciendo o apagando bits de
    // posiciones particulares (un valor de tipo int usa 32 bits, se 
    // presentarán para la explicación solamente los 8 bits de la derecha,
    // entendiendo que los bits no mostrados tiene el valor de 0)
    //
    // Font.PLAIN               00000000 (0 decimal)
    // Font.BOLD                00000001 (1 decimal)
    // Font.ITALIC              00000010 (2 decimal)
    // Font.BOLD + Font.ITALIC  00000011 (3 decimal)
    
    // Para determinar si el bit de más a la derecha (negrita) está 
    // encendido o no (tiene un valor de 1 o 0), aplicamos una máscara
    // con un AND de bits a esa posición
    //
    //  estiloFuente            00000011 &
    //  Font.BOLD               00000001
    //                          --------
    //                          00000001
    //
    //  estiloFuente            00000010 &
    //  Font.BOLD               00000001
    //                          --------
    //                          00000000
    
    // Campos para la fuente de la etiqueta
    private String nombreFuente; // Serif o SansSerif
    private int estiloFuente; // Negrita, cursiva, ambas o ninguna
    private int tamFuente; // Tamaño de la fuente

    // Dimensiones de la ventana
    private int anchoVentana;
    private int altoVentana;
    
    // Posición de la ventana
    private int posX;
    private int posY;
    
    // Color del texto de la etiqueta
    private Color colorTexto;
    
    // Constructores

    public Configuracion() {
        // Obtener dimensiones de la pantalla
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double anchoPantalla = screenSize.getWidth();
        double altoPantalla = screenSize.getHeight();

        this.nombreFuente = Font.SERIF;
        this.estiloFuente = Font.PLAIN;
        this.tamFuente = 50;
        this.anchoVentana = 400;
        this.altoVentana = 400;
        this.posX = (int)(anchoPantalla - anchoVentana) / 2;
        this.posY = (int)(altoPantalla - altoVentana) / 2;
        this.colorTexto = Color.black;
    }

    public Configuracion(String nombreFuente, int estiloFuente, 
            int tamFuente, int anchoVentana, int altoVentana, 
            int posX, int posY, Color colorTexto) {
        this.nombreFuente = nombreFuente;
        this.estiloFuente = estiloFuente;
        this.tamFuente = tamFuente;
        this.anchoVentana = anchoVentana;
        this.altoVentana = altoVentana;
        this.posX = posX;
        this.posY = posY;
        this.colorTexto = colorTexto;
    }
    
    // Métodos de acceso

    public String getNombreFuente() {
        return nombreFuente;
    }

    public void setNombreFuente(String nombreFuente) {
        this.nombreFuente = nombreFuente;
    }

    public int getEstiloFuente() {
        return estiloFuente;
    }

    public void setEstiloFuente(int estiloFuente) {
        this.estiloFuente = estiloFuente;
    }

    public int getTamFuente() {
        return tamFuente;
    }

    public void setTamFuente(int tamFuente) {
        this.tamFuente = tamFuente;
    }

    public int getAnchoVentana() {
        return anchoVentana;
    }

    public void setAnchoVentana(int anchoVentana) {
        this.anchoVentana = anchoVentana;
    }

    public int getAltoVentana() {
        return altoVentana;
    }

    public void setAltoVentana(int altoVentana) {
        this.altoVentana = altoVentana;
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public Color getColorTexto() {
        return colorTexto;
    }

    public void setColorTexto(Color colorTexto) {
        this.colorTexto = colorTexto;
    }
    
    
    
    
}
