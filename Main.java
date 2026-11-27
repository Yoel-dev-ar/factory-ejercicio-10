import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        FabricaComprobanteFiscal fabricaAr = new FabricaFacturaArgentina();
        FabricaComprobanteFiscal fabricaCl = new FabricaFacturaChile();

        // Emisión concurrente segura
        List<Thread> hilos = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            final int idx = i;
            Thread t = new Thread(() -> {
                Map<String, String> datos = new HashMap<>();
                datos.put("cuit", "20304050607");
                datos.put("importeTotal", String.valueOf(1000 * idx));
                ComprobanteFiscal comp = fabricaAr.emitirComprobante(datos);
                comp.imprimirResumen();
            });
            hilos.add(t);
        }
        for (Thread t : hilos) {
            t.start();
        }
        for (Thread t : hilos) {
            t.join();
        }

        // Emisión válida en Chile
        Map<String, String> datosCl = new HashMap<>();
        datosCl.put("rut", "76123456-7");
        datosCl.put("montoNeto", "45000");
        fabricaCl.emitirComprobante(datosCl).imprimirResumen();

        // Rechazo si falta un dato obligatorio de la jurisdicción
        try {
            Map<String, String> incompleto = new HashMap<>();
            incompleto.put("cuit", "20304050607");
            fabricaAr.emitirComprobante(incompleto);
        } catch (IllegalArgumentException e) {
            System.out.println("Bloqueo por dato faltante: " + e.getMessage());
        }
    }
}