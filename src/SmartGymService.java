import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class SmartGymService {
    private final Map<String, Cliente> clientes = new HashMap<>();
    private final Map<String, Entrenador> entrenadores = new HashMap<>();
    private final List<Reserva> reservas = new ArrayList<>();
    private final List<String> errores = new ArrayList<>();

    public void registrarCliente(Cliente c){ clientes.put(c.getId(), c); }
    public void registrarEntrenador(Entrenador e){ entrenadores.put(e.getId(), e); }

    public List<Reserva> getReservas(){ return Collections.unmodifiableList(reservas); }
    public List<String> getErrores(){ return Collections.unmodifiableList(errores); }

    public Reserva reservar(String clienteId, String entrenadorId, LocalDate fecha, LocalTime hora) throws Exception {
        return reservar(clienteId, entrenadorId, fecha, hora, null);
    }

    public Reserva reservar(String clienteId, String entrenadorId, LocalDate fecha, LocalTime hora, String comentario) throws Exception {
        Cliente c = clientes.get(clienteId);
        if (c == null) throw new IllegalArgumentException("Cliente no encontrado: " + clienteId);
        Entrenador e = entrenadores.get(entrenadorId);
        if (e == null) throw new IllegalArgumentException("Entrenador no encontrado: " + entrenadorId);

        Reserva.Horario h = new Reserva.Horario(fecha, hora);

        for (Reserva r : reservas) {
            if (r.getEntrenador().getId().equals(e.getId()) && r.getHorario().equals(h)) {
                throw new IllegalStateException("Entrenador ocupado en " + h.toString());
            }
        }
        for (Reserva r : reservas) {
            if (r.getCliente().getId().equals(c.getId()) && r.getEntrenador().getId().equals(e.getId()) && r.getHorario().equals(h)) {
                throw new IllegalStateException("Reserva duplicada para " + c.getId() + " con " + e.getId());
            }
        }

        Reserva nueva = new Reserva(c, e, h, comentario);
        reservas.add(nueva);
        return nueva;
    }

    public List<Reserva> historialPorCliente(String clienteId){
        List<Reserva> out = new ArrayList<>();
        for (Reserva r : reservas) if (r.getCliente().getId().equals(clienteId)) out.add(r);
        return out;
    }

    public void logError(String mensaje, Exception ex){
        String linea = "[ERROR] " + mensaje + (ex != null ? " -> " + ex.getMessage() : "");
        errores.add(linea);
        System.out.println(linea);
    }
}