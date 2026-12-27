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
  public NinjaDTO adicionaNinja(@RequestBody NinjaDTO ninjaDTO) {
    return ninjaService.adicionaNinja(ninjaDTO);
  }

  @PutMapping("/atualizar/{id}")
  public Optional<NinjaModel> atualizaNinja(@PathVariable Long id, @RequestBody NinjaModel ninjaAtualizado) {
    return ninjaService.atualizaNinja(id, ninjaAtualizado);
  }

  @DeleteMapping("/excluir/{id}")
  public void deletaNinjaPorID(@PathVariable Long id) {
    ninjaService.deletaNinjaPorID(id);
  }

}
