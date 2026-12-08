package com.SpringBoot.CadastroNinjas.Ninjas;
import com.SpringBoot.CadastroNinjas.Missoes.MissoesModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tb_cadastro_de_ninjas")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class NinjaModel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String nome;
  private int idade;
  private String rank;

  @Column(unique = true)
  private String email;

  @ManyToOne //Many Ninjas to One Missao
  @JoinColumn(name = "missoes_id")
  private List<MissoesModel> missoes;

}
