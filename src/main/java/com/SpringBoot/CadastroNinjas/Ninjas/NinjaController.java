package com.SpringBoot.CadastroNinjas.Ninjas;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class NinjaController {

  @GetMapping("/boasvindas")
  public String boasVindas() {
    return "Primeira mensagem da rota!";
  }

  @PostMapping("/criar-ninja")
  public String adicionaNinja() {
    return "Rota para adicionar novo Ninja";
  }

  @GetMapping("/exibe-todos-os-ninjas")
  public String exibeTodosOsNinjas() {
    return "Rota para retornar lista de Ninjas";
  }

  @GetMapping("/exibe-ninja{ID}")
  public String exibeNinjaPorID() {
    return "Rota para retornar um Ninja pelo seu ID";
  }

  @PutMapping("/atualizar-ninja{ID}")
  public String atualizaNinjaPorID() {
    return "Rota para atualizar o atributo de um Ninja pelo seu ID";
  }

  @DeleteMapping("/excluir-ninja{ID}")
  public String deletaNinjaPorID() {
    return "Rota para deletar um Ninja pelo seu ID";
  }

}
