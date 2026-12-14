package com.projeto.sistema.modelos;

import jakarta.persistence.*;

@Entity
@Table(name = "telefone_cliente")
@IdClass(TelefoneClienteId.class)
public class TelefoneCliente {

    @Id
    @ManyToOne
    @JoinColumn(name = "cpf")
    private Cliente cliente;

    @Id
    @Column(length = 15)
    private String telefone;

    public TelefoneCliente() {
    }

    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
