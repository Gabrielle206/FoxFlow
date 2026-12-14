package com.projeto.sistema.modelos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;


import java.time.LocalDate;

@Entity
@Table(name = "veterinario")
public class Veterinario extends Funcionario{

    @NotBlank(message = "O CRMV é obrigatório")
    @Column(length = 11, unique = true, nullable = false)
    private String crmv;

    public Veterinario (String cpf, String nome, LocalDate DN, String crmv) {
        super(cpf, nome, DN);
        this.crmv = crmv;
    }
    public Veterinario() {}

    public String getCrmv() {
        return crmv;
    }
    public void setCrmv(String crmv) {
        this.crmv = crmv;
    }
}
