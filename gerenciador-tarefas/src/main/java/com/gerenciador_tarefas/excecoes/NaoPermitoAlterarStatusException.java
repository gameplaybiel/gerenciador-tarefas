package com.gerenciador_tarefas.excecoes;

public class NaoPermitoAlterarStatusException extends RuntimeException {

    public NaoPermitoAlterarStatusException() {
        super();
    }

    public NaoPermitoAlterarStatusException(String message) {
        super(message);
    }
}
