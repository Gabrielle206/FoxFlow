package com.projeto.sistema.modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "animal")
public class Animal {

    @Id
    @Column(length = 6)
    private String rga;

    @NotBlank
    @Size(max = 50)
    private String nome;

    @NotBlank
    @Size(max = 20)
    private String especie;

    @NotBlank
    @Size(max = 20)
    private String raca;

    // Define o relacionamento de muitos animais para um cliente.
    // O CPF será a chave estrangeira na tabela Animal.
    @ManyToOne
    @JoinColumn(name = "cpf")
    private Cliente cliente;

    public Animal () {}

    public String getRga() {
        return rga;
    }
    public void setRga(String rga) {
        this.rga = rga;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaca() {
        return raca;
    }
    public void setRaca(String raca) {
        this.raca = raca;
    }

    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
