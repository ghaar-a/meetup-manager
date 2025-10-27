package br.com.tr.meetup_manager.controller.dto;

// Importações do Lombok para reduzir boilerplate: @Data gera getters, setters, toString, equals e hashCode;
// @NoArgsConstructor e @AllArgsConstructor criam construtores; @Builder permite o padrão Builder.
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Data: Gera automaticamente métodos getters, setters, toString, equals e hashCode via Lombok.
// Útil para DTOs, mas em TDD, teste equals e hashCode para garantir consistência em comparações.
@Data
// @Builder: Permite criar objetos usando o padrão Builder, facilitando a construção de instâncias em testes e chamadas de API.
@Builder
// @NoArgsConstructor: Cria um construtor vazio, necessário para desserialização JSON (ex.: Jackson).
@NoArgsConstructor
// @AllArgsConstructor: Cria um construtor com todos os campos, útil para inicialização direta em testes.
@AllArgsConstructor
public class MeetupDTO {

    // Campo que representa o ID do Meetup, geralmente mapeado da entidade Meetup.
    // Em TDD, teste que o ID é corretamente mapeado entre a entidade e o DTO.
    private Integer id;

    // Campo que representa um atributo de registro (ex.: código de registro da entidade Registration).
    // O nome "registrationAttribute" não é claro; sugere-se renomear para algo como "registrationCode" para maior clareza.
    // Em TDD, teste a validação desse campo (ex.: não nulo, se aplicável).
    private String registrationAttribute;

    // Campo que representa o nome ou descrição do evento Meetup.
    // Sugestão: Adicionar @NotEmpty para garantir que o campo não seja nulo ou vazio, alinhado com validações da API.
    // Em TDD, teste que a API rejeita eventos com campo vazio ou nulo.
    private String event;

    // Campo que representa o Registration associado ao Meetup, mapeado como um DTO (RegistrationDTO).
    // Representa o relacionamento @ManyToOne da entidade Meetup.
    // Em TDD, teste o mapeamento correto do Registration para RegistrationDTO e cenários onde registration é nulo.
    private RegistrationDTO registration;
}