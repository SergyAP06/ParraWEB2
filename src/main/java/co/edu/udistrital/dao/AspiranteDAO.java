// Autor: Sebastian David Lopez Perdomo
package co.edu.udistrital.dao;

import java.util.ArrayList;
import java.util.List;
import co.edu.udistrital.model.Aspirante;
import co.edu.udistrital.model.ProgramaAcademico;

public class AspiranteDAO {
    public static List<Aspirante> listaAspirantes = new ArrayList<>();
    public static List<ProgramaAcademico> listaProgramas = new ArrayList<>();

    static {
        listaProgramas.add(new ProgramaAcademico(1, "Ingeniería de Sistemas"));
        listaProgramas.add(new ProgramaAcademico(2, "Ingeniería Industrial"));
        listaProgramas.add(new ProgramaAcademico(3, "Matemática"));
        listaProgramas.add(new ProgramaAcademico(4, "Administración de empresas"));
        listaProgramas.add(new ProgramaAcademico(5, "Derecho"));
        listaProgramas.add(new ProgramaAcademico(6, "Ingeniería Temática"));
    }

    // Método para guardar (el que marcaba error)
    public void guardarAspirante(Aspirante asp) {
        listaAspirantes.add(asp);
    }

    // Método para listar (el que marcaba error)
    public List<Aspirante> obtenerTodos() {
        return listaAspirantes;
    }

    public ProgramaAcademico buscarProgramaPorId(int id) {
        for (ProgramaAcademico p : listaProgramas) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}