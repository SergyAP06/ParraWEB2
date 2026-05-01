
package co.edu.udistrital.controller;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import co.edu.udistrital.dto.AspiranteDTO;
import co.edu.udistrital.model.Aspirante;
import co.edu.udistrital.model.ProgramaAcademico;
import co.edu.udistrital.dao.AspiranteDAO;

@Named
@SessionScoped
public class AspiranteBean implements Serializable {
    
    private AspiranteDTO dto = new AspiranteDTO();
    private AspiranteDAO dao = new AspiranteDAO();

    public AspiranteBean() {}

    public String registrar() {
        Aspirante asp = new Aspirante();
        asp.setIdentificacion(dto.getIdentificacion());
        asp.setNombres(dto.getNombres());
        asp.setApellidos(dto.getApellidos());
        asp.setCorreo(dto.getCorreo());
        asp.setTelefono(dto.getTelefono());
        
        ProgramaAcademico prog = dao.buscarProgramaPorId(dto.getIdPrograma());
        asp.setPrograma(prog);

        dao.guardarAspirante(asp);

        this.dto = new AspiranteDTO();

        return "admin.xhtml?faces-redirect=true";
    }

    public List<ProgramaAcademico> getProgramas() {
        return AspiranteDAO.listaProgramas;
    }

    public List<Aspirante> getEstudiantesRegistrados() {
        return dao.obtenerTodos();
    }

    public AspiranteDTO getDto() { return dto; }
    public void setDto(AspiranteDTO dto) { this.dto = dto; }
}