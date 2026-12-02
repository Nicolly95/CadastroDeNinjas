package com.SpringBoot.CadastroNinjas;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_cadastro_de_ninjas")
public class NinjaModel {

  /**
   * Defina a entidade Ninja com os atributos: nome, idade, email, rank.
   *
   * Entidade será uma tabela que irá para o Banco de Dados, sendo obrigatório criar o atributo ID para que cada objeto tenha um ID único (chave primaria) e possa ser identificado corretamente, Long id;
   *
   * Para que uma classe se transforme em entidade usamos a annotation @Entity do Srping JPA (dependencia para trabalhar com a persistência de dados)
   *
   * Para definir que se trata de uma tabela usamos a annotation @Table() com o atributo nome da tabela em minusculo e snake case ("tb_nome_da_tabela")
   *
   * Pode ir ao site Spring Initializr, adicionar a dependencia Spring JPA à um projeto só para gerar um pom.xml e copiar sua dependência corretamente, colando no pom.xml real do projeto e resincronizar Maven Changes.
   *
   * IDs no Java não precisam de construtores, getters e setters como os outros atributos.
   * Somente declaramos o atributo ID e o próprio Java fará a incrementação dos IDs na tabela através da combinação das annotations:
   * @Id imediatamente acima do atributo que será os IDs.
   * @GeneratedValue() com a estratégia de incremento de IDs com o atributo strategy com o valor GenerationType.IDENTITY que informa que serão números gerados.
   */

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
