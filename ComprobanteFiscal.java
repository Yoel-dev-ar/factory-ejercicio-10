public class ComprobanteFiscal {
    private final String pais;
    private final String numeroComprobante;
    private final String codigoAutorizacion;
    private final String selloDigital;
    private final String xml;

    public ComprobanteFiscal(String pais, String numeroComprobante, String codigoAutorizacion, String selloDigital, String xml) {
        this.pais = pais;
        this.numeroComprobante = numeroComprobante;
        this.codigoAutorizacion = codigoAutorizacion;
        this.selloDigital = selloDigital;
        this.xml = xml;
    }

    public String getCodigoAutorizacion() {
        return codigoAutorizacion;
    }

    public void imprimirResumen() {
        System.out.println("[" + pais + "] Comprobante " + numeroComprobante
                + " | CAE/Auth: " + codigoAutorizacion
                + " | Sello: " + selloDigital);
        System.out.println("  XML: " + xml);
    }
}