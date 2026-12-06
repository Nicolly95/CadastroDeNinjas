package com.SpringBoot.CadastroNinjas.Missoes;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class MissoesController {

  @GetMapping("/missoes")
  public String exibeMissoes() {
    return "Sou uma missão";
  }
}
