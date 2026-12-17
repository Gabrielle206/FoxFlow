package com.projeto.sistema.modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "funcionario")
@Inheritance(strategy = InheritanceType.JOINED)
public class Funcionario {

    @Id
    @NotBlank(message = "O CPF é obrigatório")
    @Size(min = 11, max = 11)
    @Column(length = 11)
    private String cpf;

    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 100)
    @Column(length = 100, nullable = false)
    private String nome;

    @NotNull(message = "A data de nascimento é obrigatória")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate DN;

    public Funcionario() {
    }
    public Funcionario(String cpf, String nome, LocalDate DN) {
        this.cpf = cpf;
        this.nome = nome;
        this.DN = DN;
    }

    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDN() {
        return DN;
    }
    public void setDN(LocalDate DN) {
        this.DN = DN;
    }
}
