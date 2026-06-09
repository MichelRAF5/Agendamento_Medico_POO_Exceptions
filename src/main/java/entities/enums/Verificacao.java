package entities.enums;

public enum Verificacao {
    PACIENTE_ENCONTRADO("O paciente foi localizado no sistema."),
    PACIENTE_NAO_ENCONTRADO("Nenhum paciente cadastrado com os dados informados."),
    MEDICO_NAO_ENCONTRADO("O médico solicitado não está disponível."),
    CONSULTA_AGENDADA("A consulta foi marcada com sucesso!");

    public String retorno;

    Verificacao(String verificacao) {
        this.retorno = verificacao;
    }

    @Override
    public String toString() {
        return this.retorno;
    }
}
