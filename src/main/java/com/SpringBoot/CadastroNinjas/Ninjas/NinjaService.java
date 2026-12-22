package com.SpringBoot.CadastroNinjas.Ninjas;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NinjaService {

  private NinjaRepository ninjaRepository;
  public NinjaService(NinjaRepository ninjaRepository) {
    this.ninjaRepository = ninjaRepository;
  }

  public List<NinjaModel> exibeTodosOsNinjas() {
    return ninjaRepository.findAll();
  }

  public Optional<NinjaModel> exibeNinjaPorID(Long id) {
    return ninjaRepository.findById(id);
  }

  public NinjaModel adicionaNinja(NinjaModel ninja) {
    return ninjaRepository.save(ninja);
  }



}
