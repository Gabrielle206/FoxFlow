package com.projeto.sistema.repositorios;

import com.projeto.sistema.modelos.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

// interagir com o banco de dados
public interface AnimalRepositorio extends JpaRepository<Animal, String> {

}
