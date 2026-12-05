
PARA CRIAÇÃO DE ENTIDADES:
* Defina a entidade Ninja com os atributos: nome, idade, email, rank.
* Entidade será uma tabela que irá para o Banco de Dados, sendo obrigatório criar o atributo ID para que cada objeto tenha um ID único (chave primaria) e possa ser identificado corretamente, Long id;
* Para que uma classe se transforme em entidade usamos a annotation @Entity do Srping JPA (dependencia para trabalhar com a persistência de dados)
* Para definir que se trata de uma tabela usamos a annotation @Table() com o atributo nome da tabela em minusculo e snake case ("tb_nome_da_tabela")
* Pode ir ao site Spring Initializr, adicionar a dependencia Spring JPA à um projeto só para gerar um pom.xml e copiar sua dependência corretamente, colando no pom.xml real do projeto e resincronizar Maven Changes.
* IDs no Java não precisam de construtores, getters e setters como os outros atributos.
* Somente declaramos o atributo ID e o próprio Java fará a incrementação dos IDs na tabela através da combinação das annotations:  
 @Id imediatamente acima do atributo que será os IDs. 
 @GeneratedValue() com a estratégia de incremento de IDs com o atributo strategy com o valor GenerationType.IDENTITY que informa que serão números gerados.
 