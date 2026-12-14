package com.projeto.sistema.repositorios;

import com.projeto.sistema.modelos.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

// interagir com o banco de dados
public interface ClienteRepositorio extends JpaRepository<Cliente, String> {

}
