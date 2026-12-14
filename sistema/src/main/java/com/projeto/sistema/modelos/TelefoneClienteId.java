package com.projeto.sistema.modelos;

import java.io.Serializable;
import java.util.Objects;

public class TelefoneClienteId implements Serializable {

    private String cliente;
    private String telefone;

    public TelefoneClienteId() {
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof TelefoneClienteId)) return false;

        TelefoneClienteId other = (TelefoneClienteId) obj;

        return Objects.equals(cliente, other.cliente)
                && Objects.equals(telefone, other.telefone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cliente, telefone);
    }
}