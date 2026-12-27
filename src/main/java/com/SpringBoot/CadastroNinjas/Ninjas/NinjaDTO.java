package com.SpringBoot.CadastroNinjas.Ninjas;
import com.SpringBoot.CadastroNinjas.Missoes.MissoesModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NinjaDTO {

  private Long id;
  private String nome;
  private int idade;
  private String rank;
  private String email;
  private MissoesModel missoes;
  private double altura;

}
