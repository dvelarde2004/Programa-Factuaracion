package view.theme;

import org.json.JSONObject;
import org.json.JSONArray;

import java.awt.Color;
import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;

public class AppSettings {

    private static final String FILE_PATH = "settings.json";

    // Datos de empresa
    private String empresaNombre;
    private String empresaDireccion;
    private String empresaTelefono;
    private String empresaEmail;
    private String empresaCIF;

    // Tema
    private Color colorPrimario;
    private String fuenteBase;
    private int tamanoBase;

    // Dimensiones
    private int anchoBoton;
    private int altoBoton;
    private int anchoInput;
    private int altoInput;
    private int bordeRedondeado;

    public AppSettings() {
        loadDefaults();
        loadFromFile();
    }

    private void loadDefaults() {
        empresaNombre = "Mi Empresa";
        empresaDireccion = "";
        empresaTelefono = "";
        empresaEmail = "";
        empresaCIF = "";

        colorPrimario = new Color(0x007AFF);
        fuenteBase = "Calibri";
        tamanoBase = 16;

        anchoBoton = 140;
        altoBoton = 35;
        anchoInput = 250;
        altoInput = 30;
        bordeRedondeado = 8;
    }

    public void loadFromFile() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return;

            String content = new String(Files.readAllBytes(file.toPath()));
            JSONObject json = new JSONObject(content);

            empresaNombre = json.getString("empresaNombre");
            empresaDireccion = json.getString("empresaDireccion");
            empresaTelefono = json.getString("empresaTelefono");
            empresaEmail = json.getString("empresaEmail");
            empresaCIF = json.getString("empresaCIF");

            colorPrimario = new Color(json.getInt("colorPrimario"));
            fuenteBase = json.getString("fuenteBase");
            tamanoBase = json.getInt("tamanoBase");

            anchoBoton = json.getInt("anchoBoton");
            altoBoton = json.getInt("altoBoton");
            anchoInput = json.getInt("anchoInput");
            altoInput = json.getInt("altoInput");
            bordeRedondeado = json.getInt("bordeRedondeado");

        } catch (Exception e) {
            System.out.println("No se pudo cargar settings.json");
        }
    }

    public void save() {
        try {
            JSONObject json = new JSONObject();

            json.put("empresaNombre", empresaNombre);
            json.put("empresaDireccion", empresaDireccion);
            json.put("empresaTelefono", empresaTelefono);
            json.put("empresaEmail", empresaEmail);
            json.put("empresaCIF", empresaCIF);

            json.put("colorPrimario", colorPrimario.getRGB());
            json.put("fuenteBase", fuenteBase);
            json.put("tamanoBase", tamanoBase);

            json.put("anchoBoton", anchoBoton);
            json.put("altoBoton", altoBoton);
            json.put("anchoInput", anchoInput);
            json.put("altoInput", altoInput);
            json.put("bordeRedondeado", bordeRedondeado);

            FileWriter fw = new FileWriter(FILE_PATH);
            fw.write(json.toString(4));
            fw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GETTERS Y SETTERS
    public String getEmpresaNombre() { return empresaNombre; }
    public void setEmpresaNombre(String empresaNombre) { this.empresaNombre = empresaNombre; }

    public String getEmpresaDireccion() { return empresaDireccion; }
    public void setEmpresaDireccion(String empresaDireccion) { this.empresaDireccion = empresaDireccion; }

    public String getEmpresaTelefono() { return empresaTelefono; }
    public void setEmpresaTelefono(String empresaTelefono) { this.empresaTelefono = empresaTelefono; }

    public String getEmpresaEmail() { return empresaEmail; }
    public void setEmpresaEmail(String empresaEmail) { this.empresaEmail = empresaEmail; }

    public String getEmpresaCIF() { return empresaCIF; }
    public void setEmpresaCIF(String empresaCIF) { this.empresaCIF = empresaCIF; }

    public Color getColorPrimario() { return colorPrimario; }
    public void setColorPrimario(Color colorPrimario) { this.colorPrimario = colorPrimario; }

    public String getFuenteBase() { return fuenteBase; }
    public void setFuenteBase(String fuenteBase) { this.fuenteBase = fuenteBase; }

    public int getTamanoBase() { return tamanoBase; }
    public void setTamanoBase(int tamanoBase) { this.tamanoBase = tamanoBase; }

    public int getAnchoBoton() { return anchoBoton; }
    public void setAnchoBoton(int anchoBoton) { this.anchoBoton = anchoBoton; }

    public int getAltoBoton() { return altoBoton; }
    public void setAltoBoton(int altoBoton) { this.altoBoton = altoBoton; }

    public int getAnchoInput() { return anchoInput; }
    public void setAnchoInput(int anchoInput) { this.anchoInput = anchoInput; }

    public int getAltoInput() { return altoInput; }
    public void setAltoInput(int altoInput) { this.altoInput = altoInput; }

    public int getBordeRedondeado() { return bordeRedondeado; }
    public void setBordeRedondeado(int bordeRedondeado) { this.bordeRedondeado = bordeRedondeado; }
}
