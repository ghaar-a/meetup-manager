package br.com.tr.meetup_manager.model;

// Importações do Lombok para reduzir boilerplate: @Data gera getters/setters, toString, equals, hashCode;
// @NoArgsConstructor e @AllArgsConstructor criam construtores; @Builder permite o padrão Builder.
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Importações do Jakarta EE para anotações JPA, usadas para mapear a entidade para o banco de dados.
import jakarta.persistence.*;

// Importação para a lista de Meetups associada ao Registration.
import java.util.List;

// @Data: Gera automaticamente métodos getters, setters, toString, equals e hashCode via Lombok.
@Data
// @AllArgsConstructor: Cria um construtor com todos os campos, útil para testes e inicialização direta.
@AllArgsConstructor
// @NoArgsConstructor: Cria um construtor vazio, necessário para JPA instanciar a entidade.
@NoArgsConstructor
// @Builder: Permite criar objetos usando o padrão Builder, facilitando testes e construção de objetos complexos.
@Builder
// @Entity: Marca a classe como uma entidade JPA, mapeada para uma tabela no banco de dados.
@Entity
// @Table: Especifica que a classe é mapeada para uma tabela. Sem nome definido, usa "Registration" como padrão.
@Table
public class Registration {

    // @Id: Define o campo como chave primária da entidade.
    // @Column: Mapeia o campo para a coluna "registration_id" na tabela.
    // @GeneratedValue: Configura a geração automática do ID com estratégia IDENTITY (auto-incremento no banco).
    @Id
    @Column(name = "registration_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // @Column: Mapeia o campo para a coluna "person_name".
    // Representa o nome da pessoa registrada.
    // Sugestão: Adicionar @NotNull para garantir que o campo não seja nulo, reforçando validações em TDD.
    @Column(name = "person_name")
    private String name;

    // @Column: Mapeia o campo para a coluna "date_of_registration".
    // Observação: Usar String para datas não é ideal. Considere LocalDate ou LocalDateTime para melhor manipulação.
    // Sugestão: Adicionar @NotNull se a data for obrigatória e validar o formato em testes.
    @Column(name = "date_of_registration")
    private String dateOfRegistration;

    // @Column: Mapeia o campo para a coluna "registration".
    // O propósito desse campo não está claro (ex.: código de registro?). Considere renomear ou documentar.
    // Sugestão: Adicionar validações (ex.: @NotNull, @Size) se for um código ou identificador único.
    @Column
    private String registration;

    // @OneToMany: Define um relacionamento de um Registration para muitos Meetups.
    // mappedBy = "registration" indica que a entidade Meetup gerencia a relação via o campo "registration".
    // Sugestão: Adicionar cascade = CascadeType.ALL para gerenciar o ciclo de vida dos Meetups associados.
    // Sugestão: Usar fetch = FetchType.LAZY para otimizar o carregamento, já que a lista pode ser grande.
    @OneToMany(mappedBy = "registration")
    private List<Meetup> meetups;
}