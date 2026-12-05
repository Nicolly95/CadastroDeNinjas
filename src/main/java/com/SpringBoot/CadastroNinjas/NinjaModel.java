package com.SpringBoot.CadastroNinjas;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_cadastro_de_ninjas")
public class NinjaModel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nome;
  private int idade;
  private String email;
  private String rank;

  public NinjaModel() {
  }
  public NinjaModel(String nome, int idade, String email, String rank) {
    this.nome = nome;
    this.idade = idade;
    this.email = email;
    this.rank = rank;
  }

  public String getNome() {
    return nome;
  }
  public void setNome(String nome) {
    this.nome = nome;
  }

  public int getIdade() {
    return idade;
  }
  public void setIdade(int idade) {
    this.idade = idade;
  }

  public String getEmail() {
    return email;
  }
  public void setEmail(String email) {
    this.email = email;
  }

  public String getRank() {
    return rank;
  }
  public void setRank(String rank) {
    this.rank = rank;
  }
}
