package enumerados;

/**
 * Enumerado de prefijos internacionales (solo ejemplos más comunes).
 */
public enum Indicativo {
    ARGENTINA("+54"),
    COLOMBIA("+57"),
    CHILE("+56"),
    MEXICO("+52"),
    ESTADOS_UNIDOS("+1"),
    PERU("+51"),
    ESPAÑA("+34"),
    ECUADOR("+593"),
    VENEZUELA("+58"),
    BRASIL("+55");

    private final String codigo;

    Indicativo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}