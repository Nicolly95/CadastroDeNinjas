package com.SpringBoot.CadastroNinjas.Missoes;
import com.SpringBoot.CadastroNinjas.Ninjas.NinjaModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tb_missoes")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class MissoesModel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String nome;
  private String dificuldade;

  @OneToMany(mappedBy = "missoes") // One Missao to Many Ninjas
  @JsonIgnore
  private List<NinjaModel> ninjas;

}
