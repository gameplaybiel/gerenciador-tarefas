package com.gerenciador_tarefas.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CadastrarTarefaResponse {
    private Long id;
    private String titulo;
    private String descricao;
    private String criador;
}
