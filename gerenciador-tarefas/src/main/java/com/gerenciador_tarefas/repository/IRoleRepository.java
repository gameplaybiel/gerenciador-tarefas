package com.gerenciador_tarefas.repository;

import com.gerenciador_tarefas.entity.Role;
import com.gerenciador_tarefas.permissoes.PermissaoEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IRoleRepository extends JpaRepository<Role, Long> {
    Role findByNome(PermissaoEnum nome);
}
