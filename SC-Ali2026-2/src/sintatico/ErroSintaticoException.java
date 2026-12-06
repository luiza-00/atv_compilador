package sintatico;

public class ErroSintaticoException extends Exception {

    private static final long serialVersionUID = 1L;

    private final int linha;
    private final String lexemeEncontrado;

    public ErroSintaticoException(String mensagem, int linha, String lexemeEncontrado) {
        super(mensagem);
        this.linha = linha;
        this.lexemeEncontrado = lexemeEncontrado;
    }

    public int getLinha() {
        return linha;
    }

    public String getLexemeEncontrado() {
        return lexemeEncontrado;
    }
}
