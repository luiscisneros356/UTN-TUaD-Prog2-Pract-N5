package ar.utn.prog2.tp5.ejercicios.ejercicio_9;

public class CitaMedica {
    private String fecha;
    private String hora;
    private Paciente paciente;     // Asociación unidireccional
    private Profesional profesional; // Asociación unidireccional

    public CitaMedica(String fecha, String hora) {
        this.fecha = fecha;
        this.hora = hora;
    }

    // Métodos para establecer relaciones
    public void asignarPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public void asignarProfesional(Profesional profesional) {
        this.profesional = profesional;
    }

    // Getters y Setters
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public Paciente getPaciente() { return paciente; }
    public Profesional getProfesional() { return profesional; }
}