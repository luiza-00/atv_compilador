package sintatico;

public enum Submaquina {
    PROGRAMA("D01"),
    DECLARACOES("D02"),
    FUNCOES("D03"),
    PARAMETROS("D04"),
    COMANDOS("D05"),
    EXPRESSAO_LOGICA("D06"),
    EXPRESSAO_ARITMETICA("D07");

    private final String codigo;

    Submaquina(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}
