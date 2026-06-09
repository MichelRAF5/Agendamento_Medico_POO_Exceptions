package entities.enums;

public enum Sistema {
    FECHANDO ("Fechando o programa..."),
    RESPOSTA_INVALIDA ("Resposta inválida");

    String retorno;

    Sistema(String retorno) {
        this.retorno = retorno;
    }

    @Override
    public String toString() {
        return this.retorno;
    }
}
