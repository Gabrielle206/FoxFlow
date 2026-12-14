package com.projeto.sistema.repositorios;

import com.projeto.sistema.modelos.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

// interagir com o banco de dados
public interface FuncionarioRepositorio extends JpaRepository<Funcionario, String> {

}
