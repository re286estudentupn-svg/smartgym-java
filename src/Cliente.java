public class Cliente {
    private String id;
    private String nombre;
    private int edad;
    private String email;

    public Cliente(String id, String nombre, int edad, String email) {
        this.id = id; this.nombre = nombre; this.edad = edad; this.email = email;
    }

    public String getId()     { return id; }
    public String getNombre() { return nombre; }
    public int getEdad()      { return edad; }
    public String getEmail()  { return email; }

    public void setNombre(String v){ this.nombre = v; }
    public void setEdad(int v){ this.edad = v; }
    public void setEmail(String v){ this.email = v; }

    @Override
    public String toString() {
        return "Cliente{id='" + id + "', nombre='" + nombre + "', edad=" + edad + ", email='" + email + "'}";
    }
}