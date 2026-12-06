package sintatico;

public enum Submaquina {
    PROGRAMA("SUB01"),
    COMANDOS("SUB02"),
    EXPRESSAO_LOGICA("SUB03"),
    EXPRESSAO_ARITMETICA("SUB04");

    private final String codigo;

    Submaquina(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}
