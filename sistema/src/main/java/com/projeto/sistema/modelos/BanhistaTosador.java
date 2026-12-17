package com.projeto.sistema.modelos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

@Entity
@Table(name = "BT")
public class BanhistaTosador extends Funcionario {

    @NotBlank(message = "O id é obrigatório")
    @Column(length = 11, unique = true, nullable = false)
    private String id;

    public BanhistaTosador (String cpf, String nome, LocalDate DN, String id) {
        super(cpf, nome, DN);
        this.id = id;
    }
    public BanhistaTosador() {}

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

}
