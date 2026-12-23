package com.SpringBoot.CadastroNinjas.Ninjas;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

  @Transactional
  public Optional<NinjaModel> atualizaNinja(Long id, NinjaModel ninjaModel) {
    return ninjaRepository.findById(id).map(ninjaAtualizado -> {
      ninjaAtualizado.setNome(ninjaModel.getNome());
      ninjaAtualizado.setIdade(ninjaModel.getIdade());
      ninjaAtualizado.setEmail(ninjaModel.getEmail());
      ninjaAtualizado.setMissoes(ninjaModel.getMissoes());
      ninjaAtualizado.setRank(ninjaModel.getRank());
      return ninjaRepository.save(ninjaAtualizado);
    });
  }

  public void deletaNinjaPorID(Long id) {
    ninjaRepository.deleteById(id);
  }


}
