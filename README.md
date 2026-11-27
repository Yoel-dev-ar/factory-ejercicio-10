Ejercicio 10: Sistema Empresarial de Emisión de Comprobantes Fiscales (Patrón Factory Method)
Consigna
Contexto del problema: En un sistema financiero multinacional, la emisión de facturas electrónicas debe ajustarse estrictamente a las normativas tributarias de diferentes países, requiriendo validaciones criptográficas, formatos XML específicos y firmas digitales reguladas por cada jurisdicción.

Objetivo de aprendizaje: Desarrollar un Factory Method robusto de grado empresarial que combine seguridad estricta, validación de reglas fiscales complejas y protección contra errores de instanciación.

Requisitos funcionales:

Construir comprobantes fiscales electrónicos que incluyan códigos de autorización y sellos digitales generados según las leyes del país emisor.

Validar la integridad de los datos tributarios antes de permitir que la factoría devuelva el documento fiscal listo para su transmisión.

Restricciones técnicas:

La implementación de las factorías y sus productos debe ser completamente segura ante entornos multihilo y resistente a intentos de inyección de configuraciones inválidas.

La estructura debe impedir la creación de documentos fiscales si los datos obligatorios de la jurisdicción no están presentes en el contexto de la solicitud.

Explicación lógica
Comprobante inmutable: ComprobanteFiscal almacena país, número, código de autorización, sello digital y XML generado.

Validación previa por país: FabricaComprobanteFiscal exige campos obligatorios y delega reglas específicas y construcción a FabricaFacturaArgentina y FabricaFacturaChile.

Concurrencia segura: Los contadores correlativos usan AtomicInteger y cada emisión arma su propio comprobante sin compartir estado mutable.

Estructura del ejercicio
ComprobanteFiscal.java: Modelo del comprobante fiscal con autorización, sello y XML.

FabricaComprobanteFiscal.java: Factoría base con validación de contexto y método de construcción.

FabricaFacturaArgentina.java y FabricaFacturaChile.java: Factorías concretas por jurisdicción con numeración atómica.

Main.java: Prueba emisiones concurrentes, emisión válida y bloqueo ante datos incompletos.