/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import java.util.ArrayList;

public class ResultadoAnalisis {

    private int conteoTxt;
    private int conteoJava;
    private int conteoPdf;
    private int conteoOtros;
    private ArrayList<String> archivosEncontrados;

    public ResultadoAnalisis() {
        this.conteoTxt = 0;
        this.conteoJava = 0;
        this.conteoPdf = 0;
        this.conteoOtros = 0;
        this.archivosEncontrados = new ArrayList<>();
    }

    public void reiniciar() {
        this.conteoTxt = 0;
        this.conteoJava = 0;
        this.conteoPdf = 0;
        this.conteoOtros = 0;
        this.archivosEncontrados.clear();
    }

    public void incrementarTxt()   { conteoTxt++; }
    public void incrementarJava()  { conteoJava++; }
    public void incrementarPdf()   { conteoPdf++; }
    public void incrementarOtros() { conteoOtros++; }

    public void agregarArchivoEncontrado(String ruta) {
        archivosEncontrados.add(ruta);
    }

    public int getConteoTxt()   { return conteoTxt; }
    public int getConteoJava()  { return conteoJava; }
    public int getConteoPdf()   { return conteoPdf; }
    public int getConteoOtros() { return conteoOtros; }
    public int getTotalArchivos() {
        return conteoTxt + conteoJava + conteoPdf + conteoOtros;
    }

    public ArrayList<String> getArchivosEncontrados() {
        return archivosEncontrados;
    }
}