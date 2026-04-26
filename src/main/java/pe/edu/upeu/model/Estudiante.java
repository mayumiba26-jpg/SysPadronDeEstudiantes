package pe.edu.upeu.model;

public class Estudiante {
    private String curp;
    private String nombreCompleto;
    private String nivelEducativo;
    private String escuelaProcedencia;
    private String nombreTutor;
    private String telefonoTutor;

    public Estudiante(String curp, String nombreCompleto, String nivel, String escuela, String tutor, String tel) {
        this.curp = curp;
        this.nombreCompleto = nombreCompleto;
        this.nivelEducativo = nivel;
        this.escuelaProcedencia = escuela;
        this.nombreTutor = tutor;
        this.telefonoTutor = tel;
    }

    // Getters necesarios para que la TableView funcione
    public String getCurp() { return curp; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getNivelEducativo() { return nivelEducativo; }
    public String getEscuelaProcedencia() { return escuelaProcedencia; }
    public String getNombreTutor() { return nombreTutor; }
    public String getTelefonoTutor() { return telefonoTutor; }
}
