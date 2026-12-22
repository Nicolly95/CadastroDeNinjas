package com.SpringBoot.CadastroNinjas.Ninjas;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/ninjas")
public class NinjaController {

  private NinjaService ninjaService;
  public NinjaController(NinjaService ninjaService) {
    this.ninjaService = ninjaService;
  }

  @GetMapping("/exibir")
  public List<NinjaModel> exibeTodosOsNinjas() {
    return ninjaService.exibeTodosOsNinjas();
  }

  @GetMapping("/exibir/{id}")
  public Optional<NinjaModel> exibeNinjaPorID(@PathVariable Long id) {
    return ninjaService.exibeNinjaPorID(id);
  }

  @PostMapping("/criar")
  public NinjaModel adicionaNinja(@RequestBody NinjaModel ninja) {
    return ninjaService.adicionaNinja(ninja);
  }

  @PutMapping("/atualizar/{id}")
  public String atualizaNinjaPorID() {
    return "Rota para atualizar o atributo de um Ninja pelo seu ID";
  }

  @DeleteMapping("/excluir/{id}")
  public String deletaNinjaPorID() {
    return "Rota para deletar um Ninja pelo seu ID";
  }

}
