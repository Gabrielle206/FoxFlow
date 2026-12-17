package com.projeto.sistema.controle;

import com.projeto.sistema.modelos.BanhistaTosador;
import com.projeto.sistema.modelos.Funcionario;
import com.projeto.sistema.modelos.Recepcionista;
import com.projeto.sistema.modelos.Veterinario;
import com.projeto.sistema.repositorios.FuncionarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;

import java.util.Optional;

@Controller
public class FuncionarioController {

    @Autowired
    private FuncionarioRepositorio funcionarioRepositorio;

    @GetMapping("/cadastroFuncionario")
    public ModelAndView cadastrar(Funcionario funcionario) {
        ModelAndView mv = new ModelAndView("adm/funcionario/C-funcionario");
        mv.addObject("funcionario", funcionario);

        // preenche categoria e registro na edição
        if (funcionario instanceof Veterinario v) {
            mv.addObject("categoria", "veterinario");
            mv.addObject("registro", v.getCrmv());
        } else if (funcionario instanceof Recepcionista r) {
            mv.addObject("categoria", "recepcionista");
            mv.addObject("registro", r.getId());
        } else if (funcionario instanceof BanhistaTosador b) {
            mv.addObject("categoria", "banhista");
            mv.addObject("registro", b.getId());
        }
        return mv;
    }

    @GetMapping("/listarFuncionario")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("adm/funcionario/R-funcionario");
        mv.addObject("ListaFuncionarios", funcionarioRepositorio.findAll());
        return mv;
    }

    @GetMapping("/editarFuncionario/{id}")
    public ModelAndView editar(@PathVariable("id") String id) {
        Optional<Funcionario> funcionario = funcionarioRepositorio.findById(id);
        if(funcionario.isPresent()) {
            ModelAndView mv = cadastrar(funcionario.get());
            mv.addObject("editando", true);
            return mv;
        }
        return new ModelAndView("redirect:/listarFuncionario");
    }

    @GetMapping("/removerFuncionario/{id}")
    public ModelAndView remover(@PathVariable("id") String id, RedirectAttributes attributes) {
        Optional<Funcionario> funcionario = funcionarioRepositorio.findById(id);
        if(funcionario.isPresent()) {
            funcionarioRepositorio.delete(funcionario.get());
            attributes.addFlashAttribute("sucesso", "Funcionario removido com sucesso!");
        } else {
            attributes.addFlashAttribute("erro", "Funcionario não encontrado!");
        }
        // Redireciona para a listagem (agora o flashAttribute funciona!)
        return new ModelAndView("redirect:/listarFuncionario");
    }

    @PostMapping("/salvarFuncionario")
    public ModelAndView salvar(@Valid Funcionario funcionario, BindingResult result,
                               @RequestParam String categoria,
                               @RequestParam String registro,
                               @RequestParam(defaultValue = "false") boolean editando,
                               RedirectAttributes attributes) {

        String cpf = funcionario.getCpf();
        Funcionario novo = switch (categoria) {
            case "veterinario" -> new Veterinario(cpf, funcionario.getNome(), funcionario.getDN(), registro);
            case "recepcionista" -> new Recepcionista(cpf, funcionario.getNome(), funcionario.getDN(), registro);
            case "banhista" -> new BanhistaTosador(cpf, funcionario.getNome(), funcionario.getDN(), registro);
            default -> null;
        };

        String erro = null;
        if (result.hasErrors() || novo == null || registro.isBlank()) {
            erro = "O preenchimento dos campos é obrigatório!";
        } else {
            Optional<Funcionario> existente = funcionarioRepositorio.findById(cpf);
            if (existente.isPresent() && !editando) {
                erro = "CPF já cadastrado!";
            } else if (existente.isPresent() && existente.get().getClass() != novo.getClass()) {
                erro = "Não é possível mudar a categoria. Remova e cadastre novamente.";
            }
        }

        if (erro != null) {
            ModelAndView mv = cadastrar(funcionario);
            mv.addObject("categoria", categoria);
            mv.addObject("registro", registro);
            mv.addObject("editando", editando);
            mv.addObject("erro", erro);
            return mv;
        }

        funcionarioRepositorio.saveAndFlush(novo);
        attributes.addFlashAttribute("sucesso", "Funcionario salvo com sucesso!");
        return new ModelAndView("redirect:/cadastroFuncionario");
    }
}
