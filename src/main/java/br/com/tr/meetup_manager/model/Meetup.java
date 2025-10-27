package br.com.tr.meetup_manager.model;

// Importações do Lombok para reduzir boilerplate: @Data gera getters, setters, toString, equals e hashCode;
// @NoArgsConstructor e @AllArgsConstructor criam construtores; @Builder permite o padrão Builder.
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Importações do Jakarta EE para anotações JPA, usadas para mapear a entidade para o banco de dados.
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

// @Data: Gera automaticamente métodos getters, setters, toString, equals e hashCode via Lombok.
// Útil para simplificar a entidade, mas deve-se testar equals e hashCode em TDD para garantir consistência.
@Data
// @NoArgsConstructor: Cria um construtor vazio, necessário para JPA instanciar a entidade ao carregar do banco.
@NoArgsConstructor
// @AllArgsConstructor: Cria um construtor com todos os campos, útil para testes e inicialização direta.
@AllArgsConstructor
// @Builder: Permite criar objetos usando o padrão Builder, facilitando a construção de instâncias em testes TDD.
@Builder
// @Entity: Marca a classe como uma entidade JPA, mapeada para uma tabela no banco de dados (nome padrão: "Meetup").
@Entity
public class Meetup {

    // @Id: Define o campo como chave primária da entidade.
    // @GeneratedValue: Configura a geração automática do ID com estratégia IDENTITY (auto-incremento no banco).
    // Em TDD, teste que o ID é gerado corretamente ao persistir a entidade.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // @Column: Mapeia o campo para a coluna "event" na tabela (nome padrão, já que não especificado).
    // Representa o nome ou descrição do evento Meetup.
    // Sugestão: Adicionar @NotNull para garantir que o campo não seja nulo e testar essa validação em TDD.
    @Column
    private String event;

    // @JoinColumn: Define a coluna "id_registration" como chave estrangeira para a entidade Registration.
    // @ManyToOne: Indica que muitos Meetups podem estar associados a uma única Registration.
    // Sugestão: Adicionar fetch = FetchType.LAZY para otimizar carregamento, já que a relação pode não ser sempre necessária.
    // Em TDD, teste o relacionamento bidirecional com Registration e cenários com null.
    @JoinColumn(name = "id_registration")
    @ManyToOne
    private Registration registration;

    // @Column: Mapeia o campo para a coluna "meetupDate" na tabela.
    // Representa a data do Meetup, mas usar String não é ideal para manipulação de datas.
    // Sugestão: Substituir por LocalDate ou LocalDateTime (pacote java.time) para melhor consistência.
    // Em TDD, teste a validação do formato da data e cenários de datas inválidas.
    @Column
    private String meetupDate;

    // @Column: Mapeia o campo para a coluna "registered" na tabela.
    // Indica se o Meetup está registrado (true/false).
    // Sugestão: Adicionar @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT FALSE") para definir um valor padrão.
    // Em TDD, teste que o valor padrão é aplicado e que o campo não pode ser nulo.
    @Column
    private Boolean registered;
}