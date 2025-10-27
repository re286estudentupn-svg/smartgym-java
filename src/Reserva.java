import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class Reserva {
    public static int TOTAL_RESERVAS = 0;

    private final String id;
    private final Cliente cliente;
    private final Entrenador entrenador;
    private final Horario horario;
    private final String comentario;

    public Reserva(Cliente cliente, Entrenador entrenador, Horario horario) {
        this(cliente, entrenador, horario, null);
    }

    public Reserva(Cliente cliente, Entrenador entrenador, Horario horario, String comentario) {
        this.id = "R-" + String.format("%04d", ++TOTAL_RESERVAS);
        this.cliente = cliente;
        this.entrenador = entrenador;
        this.horario = horario;
        this.comentario = comentario;
    }

    public String getId(){ return id; }
    public Cliente getCliente(){ return cliente; }
    public Entrenador getEntrenador(){ return entrenador; }
    public Horario getHorario(){ return horario; }
    public String getComentario(){ return comentario; }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Reserva)) return false;
        Reserva r = (Reserva) o;
        return Objects.equals(entrenador.getId(), r.entrenador.getId())
            && Objects.equals(horario, r.horario);
    }

    @Override
    public int hashCode(){
        return Objects.hash(entrenador.getId(), horario);
    }

    @Override
    public String toString(){
        return id + " | cliente=" + cliente.getId() + " | entrenador=" + entrenador.getId() + " | " + horario
               + (comentario != null ? " | nota=" + comentario : "");
    }

    public static class Horario {
        private final LocalDate fecha;
        private final LocalTime hora;

        public Horario(LocalDate fecha, LocalTime hora) {
            this.fecha = fecha; this.hora = hora;
        }

        public LocalDate getFecha(){ return fecha; }
        public LocalTime getHora(){ return hora; }

        @Override
        public boolean equals(Object o){
            if (this == o) return true;
            if (!(o instanceof Horario)) return false;
            Horario h = (Horario) o;
            return Objects.equals(fecha, h.fecha) && Objects.equals(hora, h.hora);
        }

        @Override
        public int hashCode(){ return Objects.hash(fecha, hora); }

        @Override
        public String toString(){ return "fecha=" + fecha + " hora=" + hora; }
    }
}