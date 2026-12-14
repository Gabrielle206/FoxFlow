package com.projeto.sistema.modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @Column(length = 11)
    private String cpf;

    @NotBlank
    @Size(max = 100)
    private String nome;

    // Define um relacionamento de um cliente para vários endereços.
    // mappedBy indica que o relacionamento é controlado pelo atributo "cliente"
    // existente na classe EnderecoCliente.
    // CascadeType.ALL propaga as operações de persistência para os endereços.
    // orphanRemoval remove o endereço do banco quando ele é desvinculado do cliente.
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EnderecoCliente> enderecos = new ArrayList<>();

    // Define um relacionamento de um cliente para vários telefones.
    // mappedBy indica que o relacionamento é controlado pelo atributo "cliente"
    // existente na classe TelefoneCliente.
    // CascadeType.ALL propaga as operações de persistência para os telefones.
    // orphanRemoval remove o telefone do banco quando ele é desvinculado do cliente.
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TelefoneCliente> telefones = new ArrayList<>();

    // Um cliente pode possuir vários animais.
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Animal> animais = new ArrayList<>();

    // Construtor vazio exigido pelo JPA.
    public Cliente() {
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

    public List<EnderecoCliente> getEnderecos() {
        return enderecos;
    }
    public void setEnderecos(List<EnderecoCliente> enderecos) {
        this.enderecos = enderecos;
    }

    public List<TelefoneCliente> getTelefones() {
        return telefones;
    }
    public void setTelefones(List<TelefoneCliente> telefones) {
        this.telefones = telefones;
    }

    public List<Animal> getAnimais() {
        return animais;
    }
    public void setAnimais(List<Animal> animais) {
        this.animais = animais;
    }
}
