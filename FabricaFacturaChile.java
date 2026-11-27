import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class FabricaFacturaChile extends FabricaComprobanteFiscal {
    private final AtomicInteger folio = new AtomicInteger(500);

    @Override
    protected String codigoJurisdiccion() {
        return "CL";
    }

    @Override
    protected void validarDatosJurisdiccion(Map<String, String> datos) {
        String rut = exigirCampo(datos, "rut");
        exigirCampo(datos, "montoNeto");
        if (rut.length() < 7) {
            throw new IllegalArgumentException("RUT inválido para CL.");
        }
    }

    @Override
    protected ComprobanteFiscal construirComprobante(Map<String, String> datos) {
        int nro = folio.incrementAndGet();
        String rut = exigirCampo(datos, "rut");
        String neto = exigirCampo(datos, "montoNeto");
        String auth = "DTE-CL-" + nro;
        String sello = "TIMBRE_CL_" + Integer.toHexString((rut + neto + nro).hashCode()).toUpperCase();
        String xml = "<DTEChile rut='" + rut + "' neto='" + neto + "' auth='" + auth + "'/>";
        return new ComprobanteFiscal("CL", "DTE-33-" + nro, auth, sello, xml);
    }
}