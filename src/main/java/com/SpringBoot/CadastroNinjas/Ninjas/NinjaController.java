package com.SpringBoot.CadastroNinjas.Ninjas;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ninjas")
public class NinjaController {

  @GetMapping("/exibe")
  public String exibeTodosOsNinjas() {
    return "Rota para retornar lista de Ninjas";
  }

  @GetMapping("/exibe{ID}")
  public String exibeNinjaPorID() {
    return "Rota para retornar um Ninja pelo seu ID";
  }

  @PostMapping("/criar")
  public String adicionaNinja() {
    return "Rota para adicionar novo Ninja";
  }

  @PutMapping("/atualizar{ID}")
  public String atualizaNinjaPorID() {
    return "Rota para atualizar o atributo de um Ninja pelo seu ID";
  }

  @DeleteMapping("/excluir{ID}")
  public String deletaNinjaPorID() {
    return "Rota para deletar um Ninja pelo seu ID";
  }

}
