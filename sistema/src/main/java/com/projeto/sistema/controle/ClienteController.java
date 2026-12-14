package com.projeto.sistema.controle;

import com.projeto.sistema.modelos.Cliente;
import com.projeto.sistema.modelos.EnderecoCliente;
import com.projeto.sistema.modelos.TelefoneCliente;
import com.projeto.sistema.repositorios.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;

import java.util.Optional;

@Controller
public class ClienteController {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @GetMapping("/cadastroCliente")
    public ModelAndView cadastrar(Cliente cliente) {
        // O formulário precisa de um endereço e um telefone para preencher
        if (cliente.getEnderecos().isEmpty()) {
            cliente.getEnderecos().add(new EnderecoCliente());
        }
        if (cliente.getTelefones().isEmpty()) {
            cliente.getTelefones().add(new TelefoneCliente());
        }
        ModelAndView mv = new ModelAndView("adm/cliente/C-cliente");
        mv.addObject("cliente", cliente);
        return mv;
    }

    @GetMapping("/listarCliente")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("adm/cliente/R-cliente");
        mv.addObject("ListaClientes", clienteRepositorio.findAll());
        return mv;
    }

    @GetMapping("/editarCliente/{id}")
    public ModelAndView editar(@PathVariable("id") String id) {
        Optional<Cliente> cliente = clienteRepositorio.findById(id);
        if(cliente.isPresent()) {
            ModelAndView mv = cadastrar(cliente.get());
            mv.addObject("editando", true);
            return mv;
        }
        return new ModelAndView("redirect:/listarCliente");
    }

    @GetMapping("/removerCliente/{id}")
    public ModelAndView remover(@PathVariable("id") String id, RedirectAttributes attributes) {
        Optional<Cliente> cliente = clienteRepositorio.findById(id);
        if(cliente.isPresent()) {
            clienteRepositorio.delete(cliente.get());
            attributes.addFlashAttribute("sucesso", "Cliente removido com sucesso!");
        } else {
            attributes.addFlashAttribute("erro", "Cliente não encontrado!");
        }
        return new ModelAndView("redirect:/listarCliente");
    }

    @PostMapping("/salvarCliente")
    public ModelAndView salvar(@Valid Cliente cliente, BindingResult result, RedirectAttributes attributes) {
        if(result.hasErrors()) {
            System.out.println(result.getAllErrors());
            ModelAndView mv = cadastrar(cliente);
            mv.addObject("erro", "O preenchimento dos campos é obrigatório!");
            return mv;
        }

        EnderecoCliente endereco = cliente.getEnderecos().get(0);
        TelefoneCliente telefone = cliente.getTelefones().get(0);
        Optional<Cliente> existente = clienteRepositorio.findById(cliente.getCpf());

        if (existente.isPresent()) {
            // Atualiza o cliente sem apagar os animais dele
            Cliente atual = existente.get();
            atual.setNome(cliente.getNome());

            if (atual.getEnderecos().isEmpty()) {
                endereco.setCliente(atual);
                atual.getEnderecos().add(endereco);
            } else {
                EnderecoCliente salvo = atual.getEnderecos().get(0);
                salvo.setEstado(endereco.getEstado());
                salvo.setCidade(endereco.getCidade());
                salvo.setBairro(endereco.getBairro());
                salvo.setRua(endereco.getRua());
                salvo.setNumero(endereco.getNumero());
            }

            boolean jaTem = atual.getTelefones().stream()
                    .anyMatch(t -> t.getTelefone().equals(telefone.getTelefone()));
            if (!jaTem) {
                if (!atual.getTelefones().isEmpty()) {
                    atual.getTelefones().remove(0);
                }
                telefone.setCliente(atual);
                atual.getTelefones().add(0, telefone);
            }
            cliente = atual;
        } else {
            // Liga o endereço e o telefone ao novo cliente
            endereco.setCliente(cliente);
            telefone.setCliente(cliente);
        }

        clienteRepositorio.saveAndFlush(cliente);
        attributes.addFlashAttribute("sucesso", "Cliente salvo com sucesso!");
        return new ModelAndView("redirect:/cadastroCliente");
    }
}