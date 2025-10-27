import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class SmartGymApp {
    public static void main(String[] args) {
        SmartGymService svc = new SmartGymService();

        Cliente c1 = new Cliente("CLI-001", "Alex", 23, "alex@mail.com");
        Entrenador e1 = new Entrenador("ENT-001", "Renzo", "renzo@mail.com", "Fuerza");
        svc.registrarCliente(c1);
        svc.registrarEntrenador(e1);

        LocalDate fecha = LocalDate.now().plusDays(1);
        LocalTime hora  = LocalTime.of(10, 0);

        try {
            var r1 = svc.reservar("CLI-001", "ENT-001", fecha, hora);
            System.out.println("OK reserva: " + r1);
        } catch (Exception ex) {
            svc.logError("Fallo en reserva A", ex);
        }

        try {
            var r2 = svc.reservar("CLI-001", "ENT-001", fecha, hora, "nota extra");
            System.out.println("OK reserva: " + r2);
        } catch (Exception ex) {
            svc.logError("Fallo en reserva B (duplicada)", ex);
        }

        try {
            var r3 = svc.reservar("CLI-XXX", "ENT-001", fecha, hora.plusHours(1));
            System.out.println("OK reserva: " + r3);
        } catch (Exception ex) {
            svc.logError("Fallo en reserva C (cliente inexistente)", ex);
        }

        List<Reserva> hist = svc.historialPorCliente("CLI-001");
        System.out.println("Historial de CLI-001:");
        for (Reserva r : hist) System.out.println(" - " + r);

        System.out.println("Total de reservas: " + Reserva.TOTAL_RESERVAS);
    }
}