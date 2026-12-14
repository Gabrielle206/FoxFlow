package com.projeto.sistema.controle;

import com.projeto.sistema.modelos.Funcionario;
import com.projeto.sistema.repositorios.FuncionarioRepositorio;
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
public class FuncionarioController {

    @Autowired
    private FuncionarioRepositorio funcionarioRepositorio;

    @GetMapping("/cadastroFuncionario")
    public ModelAndView cadastrar(Funcionario funcionario) {
        // Apenas prepara a tela de cadastro/edição
        ModelAndView mv = new ModelAndView("adm/funcionario/cadastro");
        mv.addObject("funcionario", funcionario);
        return mv;
    }

    @GetMapping("/listarFuncionario")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("adm/funcionario/lista");
        mv.addObject("ListaFuncionarios", funcionarioRepositorio.findAll());
        return mv;
    }

    @GetMapping("/editarFuncionario/{id}")
    public ModelAndView editar(@PathVariable("id") String id) {
        Optional<Funcionario> funcionario = funcionarioRepositorio.findById(id);
        if(funcionario.isPresent()) {
            return cadastrar(funcionario.get());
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
    public ModelAndView salvar(@Valid Funcionario funcionario, BindingResult result, RedirectAttributes attributes) {
        if(result.hasErrors()) {
            System.out.println(result.getAllErrors());
            ModelAndView mv = cadastrar(funcionario);
            mv.addObject("erro", "O preenchimento dos campos é obrigatório!");
            return mv;
        }

        funcionarioRepositorio.saveAndFlush(funcionario);
        attributes.addFlashAttribute("sucesso", "Funcionario salvo com sucesso!");

        // Redireciona de volta para o cadastro limpo (ou para a lista)
        return new ModelAndView("redirect:/cadastroFuncionario");
    }
}
