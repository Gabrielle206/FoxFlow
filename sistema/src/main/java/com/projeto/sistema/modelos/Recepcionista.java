package com.projeto.sistema.modelos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;


import java.time.LocalDate;

@Entity
@Table(name = "recepcionista")
public class Recepcionista extends Funcionario{

    @NotBlank(message = "O CRMV é obrigatório")
    @Column(length = 11, unique = true, nullable = false)
    private String id;

    public Recepcionista (String cpf, String nome, LocalDate DN, String id) {
        super(cpf, nome, DN);
        this.id = id;
    }
    public Recepcionista() {}

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
}
