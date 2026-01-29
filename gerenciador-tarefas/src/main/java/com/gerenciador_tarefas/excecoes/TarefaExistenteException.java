package com.gerenciador_tarefas.excecoes;

public class TarefaExistenteException extends RuntimeException {

    public TarefaExistenteException(){}

    public TarefaExistenteException(String mensagem){
        super(mensagem);
    }
}
