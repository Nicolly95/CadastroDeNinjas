package com.SpringBoot.CadastroNinjas.Ninjas;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class NinjaService {

  private NinjaRepository ninjaRepository;
  private NinjaMapper ninjaMapper;

  public NinjaService(NinjaRepository ninjaRepository, NinjaMapper ninjaMapper) {
    this.ninjaRepository = ninjaRepository;
    this.ninjaMapper = ninjaMapper;
  }

  public List<NinjaModel> exibeTodosOsNinjas() {
    return ninjaRepository.findAll();
  }

  public Optional<NinjaModel> exibeNinjaPorID(Long id) {
    return ninjaRepository.findById(id);
  }

  public NinjaDTO adicionaNinja(NinjaDTO ninjaDTO) {
    NinjaModel ninjaModel = ninjaMapper.map(ninjaDTO);            // mapeia ninjaDTO em ninjaModel
    NinjaModel ninjaSalvo = ninjaRepository.save(ninjaModel);     // persiste ninjaModel ao BD e salva como ninjaSalvo
    return ninjaMapper.map(ninjaSalvo);                           // mapeia ninjaSalvo em ninjaDTO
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
