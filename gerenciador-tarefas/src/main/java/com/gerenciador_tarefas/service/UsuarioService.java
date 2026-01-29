package com.gerenciador_tarefas.service;

import com.gerenciador_tarefas.entity.Usuario;
import com.gerenciador_tarefas.repository.IRoleRepository;
import com.gerenciador_tarefas.repository.IUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UsuarioService {

    @Autowired
    private IUsuarioRepository iUsuarioRepository;

    @Autowired
    private IRoleRepository iRoleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario salvarUsuario(Usuario usuario){

        usuario.setRoles(usuario.getRoles()
                .stream()
                .map(role -> iRoleRepository.findByNome(role.getNome()))
                .toList());
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return this.iUsuarioRepository.save(usuario);
    }

    public List<Usuario> obtemUsuario(){
        return this.iUsuarioRepository.findAll();
    }

    public Usuario atualizarUsuario(Usuario usuario){
        usuario.setRoles(usuario.getRoles()
                .stream()
                .map(role -> iRoleRepository.findByNome(role.getNome()))
                .toList());
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return this.iUsuarioRepository.save(usuario);
    }

    public Optional<Usuario> obterUsuarioId(Long usuarioId){
        return this.iUsuarioRepository.findById(usuarioId);
    }

    public void excluirUsuario(Usuario usuario){
        this.iUsuarioRepository.deleteById(usuario.getId());
    }
}
