import java.util.Map;

public abstract class FabricaComprobanteFiscal {
    protected abstract String codigoJurisdiccion();

    protected abstract void validarDatosJurisdiccion(Map<String, String> datos);

    protected abstract ComprobanteFiscal construirComprobante(Map<String, String> datos);

    public final ComprobanteFiscal emitirComprobante(Map<String, String> datos) {
        if (datos == null) {
            throw new IllegalArgumentException("El contexto de datos fiscales no puede ser nulo.");
        }
        validarDatosJurisdiccion(datos);
        return construirComprobante(datos);
    }

    protected String exigirCampo(Map<String, String> datos, String clave) {
        String valor = datos.get(clave);
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("Falta el dato obligatorio '" + clave + "' para " + codigoJurisdiccion());
        }
        return valor.trim();
    }
}