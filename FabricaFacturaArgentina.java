import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class FabricaFacturaArgentina extends FabricaComprobanteFiscal {
    private final AtomicInteger correlativo = new AtomicInteger(100);

    @Override
    protected String codigoJurisdiccion() {
        return "AR";
    }

    @Override
    protected void validarDatosJurisdiccion(Map<String, String> datos) {
        String cuit = exigirCampo(datos, "cuit");
        exigirCampo(datos, "importeTotal");
        if (!cuit.matches("\\d{11}")) {
            throw new IllegalArgumentException("CUIT inválido para AR (debe tener 11 dígitos).");
        }
    }

    @Override
    protected ComprobanteFiscal construirComprobante(Map<String, String> datos) {
        int nro = correlativo.incrementAndGet();
        String cuit = exigirCampo(datos, "cuit");
        String total = exigirCampo(datos, "importeTotal");
        String cae = "CAE-AR-" + cuit.substring(0, 4) + "-" + nro;
        String sello = "FIRMA_AR_" + Integer.toHexString((cuit + total + nro).hashCode()).toUpperCase();
        String xml = "<FacturaAR cuit='" + cuit + "' total='" + total + "' cae='" + cae + "'/>";
        return new ComprobanteFiscal("AR", "FC-A-" + nro, cae, sello, xml);
    }
}