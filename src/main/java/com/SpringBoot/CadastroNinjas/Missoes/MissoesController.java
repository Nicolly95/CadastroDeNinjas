package com.SpringBoot.CadastroNinjas.Missoes;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/missoes")
public class MissoesController {

  @GetMapping("/exibir")
  public String exibeMissoes() {
    return "Lista missões:";
  }

  @PostMapping("/criar")
  public String criaMissoes() {
    return "Cira missões";
  }

  @PutMapping("/atualizar{ID}")
  public String atualizaMissoes() {
    return "Atualiza missões";
  }

  @DeleteMapping("/excluir{ID}")
  public String deletaMissoes() {
    return "Deleta missões";
  }

}
