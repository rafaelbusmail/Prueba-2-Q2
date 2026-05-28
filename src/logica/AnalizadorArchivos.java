/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import java.io.File;

public class AnalizadorArchivos {

    private ResultadoAnalisis resultado;

    public AnalizadorArchivos() {
        this.resultado = new ResultadoAnalisis();
    }

    public boolean validarDirectorio(String ruta) {
        if (ruta == null || ruta.trim().isEmpty()) {
            return false;
        }
        try {
            File dir = new File(ruta.trim());
            return dir.exists() && dir.isDirectory();
        } catch (Exception e) {
            System.err.println("Error validando directorio: " + e.getMessage());
            return false;
        }
    }

    public ResultadoAnalisis analizar(String ruta, String textoBusqueda) {
        resultado.reiniciar();
        try {
            File dirRaiz = new File(ruta.trim());
            contarPorExtension(dirRaiz);
            buscarPorNombre(dirRaiz, textoBusqueda.trim().toLowerCase());
        } catch (Exception e) {
            System.err.println("Error durante el análisis: " + e.getMessage());
        }
        return resultado;
    }

    private void contarPorExtension(File directorio) {
        File[] contenido = directorio.listFiles();
        if (contenido == null) {
            return;
        }

        for (File archivo : contenido) {
            if (archivo.isDirectory()) {
                contarPorExtension(archivo); 
            } else if (archivo.isFile()) {
                clasificarArchivo(archivo.getName());
            }
        }
    }

    private void clasificarArchivo(String nombreArchivo) {
        String nombre = nombreArchivo.toLowerCase();

        if (nombre.endsWith(".txt")) {
            resultado.incrementarTxt();
        } else if (nombre.endsWith(".java")) {
            resultado.incrementarJava();
        } else if (nombre.endsWith(".pdf")) {
            resultado.incrementarPdf();
        } else {
            resultado.incrementarOtros();
        }
    }


    private void buscarPorNombre(File directorio, String textoBusqueda) {
        File[] contenido = directorio.listFiles();
        if (contenido == null) {
            return;
        }

        for (File archivo : contenido) {
            if (archivo.isDirectory()) {
                buscarPorNombre(archivo, textoBusqueda);
            } else if (archivo.isFile()) {
                if (archivo.getName().toLowerCase().contains(textoBusqueda)) {
                    resultado.agregarArchivoEncontrado(archivo.getAbsolutePath());
                }
            }
        }
    }
}