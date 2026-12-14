package com.projeto.sistema.controle;

import com.projeto.sistema.modelos.Animal;
import com.projeto.sistema.repositorios.AnimalRepositorio;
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
public class AnimalController {

    @Autowired
    private AnimalRepositorio animalRepositorio;

    @GetMapping("/cadastroAnimal")
    public ModelAndView cadastrar(Animal animal) {
        // Apenas prepara a tela de cadastro/edição
        ModelAndView mv = new ModelAndView("adm/animal/C-animal");
        mv.addObject("animal", animal);
        return mv;
    }

    @GetMapping("/listarAnimal")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("adm/animal/R-animal");
        mv.addObject("ListaAnimal", animalRepositorio.findAll());
        return mv;
    }

    @GetMapping("/editarAnimal/{id}")
    public ModelAndView editar(@PathVariable("id") String id) {
        Optional<Animal> animal = animalRepositorio.findById(id);
        if(animal.isPresent()) {
            ModelAndView mv = cadastrar(animal.get());
            mv.addObject("editando", true);
            return mv;
        }
        return new ModelAndView("redirect:/listarAnimal");
    }

    @GetMapping("/removerAnimal/{id}")
    public ModelAndView remover(@PathVariable("id") String id, RedirectAttributes attributes) {
        Optional<Animal> animal = animalRepositorio.findById(id);
        if(animal.isPresent()) {
            animalRepositorio.delete(animal.get());
            attributes.addFlashAttribute("sucesso", "Animal removido com sucesso!");
        } else {
            attributes.addFlashAttribute("erro", "Animal não encontrado!");
        }
        // Redireciona para a listagem
        return new ModelAndView("redirect:/listarAnimal");
    }

    @PostMapping("/salvarAnimal")
    public ModelAndView salvar(@Valid Animal animal, BindingResult result, RedirectAttributes attributes) {
        if(result.hasErrors()) {
            System.out.println(result.getAllErrors());
            ModelAndView mv = cadastrar(animal);
            mv.addObject("erro", "O preenchimento dos campos é obrigatório!");
            return mv;
        }

        animalRepositorio.saveAndFlush(animal);
        attributes.addFlashAttribute("sucesso", "Animal salvo com sucesso!");

        // Redireciona de volta para o cadastro limpo (ou para a lista)
        return new ModelAndView("redirect:/cadastroAnimal");
    }
}