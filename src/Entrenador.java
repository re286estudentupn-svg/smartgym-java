public class Entrenador {
    private String id;
    private String nombre;
    private String email;
    private String especialidad;

    public Entrenador(String id, String nombre, String email, String especialidad) {
        this.id = id; this.nombre = nombre; this.email = email; this.especialidad = especialidad;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getEspecialidad() { return especialidad; }

    public void setNombre(String v){ this.nombre = v; }
    public void setEmail(String v){ this.email = v; }
    public void setEspecialidad(String v){ this.especialidad = v; }

    @Override
    public String toString() {
        return "Entrenador{id='" + id + "', nombre='" + nombre + "', email='" + email + "', esp='" + especialidad + "'}";
    }
}