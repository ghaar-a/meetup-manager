package br.com.tr.meetup_manager.controller.dto;

// Importação do Jakarta Bean Validation para anotações de validação (ex.: @NotEmpty).
import jakarta.validation.constraints.NotEmpty;
// Importações do Lombok para reduzir boilerplate: @Data gera getters, setters, toString, equals e hashCode;
// @NoArgsConstructor e @AllArgsConstructor criam construtores; @Builder permite o padrão Builder.
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Data: Gera automaticamente métodos getters, setters, toString, equals e hashCode via Lombok.
// Útil para DTOs, mas em TDD, teste equals e hashCode para garantir consistência em comparações.
@Data
// @AllArgsConstructor: Cria um construtor com todos os campos, útil para inicialização direta em testes.
@AllArgsConstructor
// @NoArgsConstructor: Cria um construtor vazio, necessário para desserialização JSON.
@NoArgsConstructor
// @Builder: Permite criar objetos usando o padrão Builder, facilitando a construção de instâncias em testes e chamadas de API.
@Builder
public class RegistrationDTO {

    // Campo que representa o ID do Registration, geralmente mapeado da entidade Registration.
    // Em TDD, teste que o ID é corretamente mapeado entre a entidade e o DTO.
    private Integer id;

    // Campo que representa o nome da pessoa registrada.
    // @NotEmpty: Garante que o campo não seja nulo nem vazio, com validação automática pelo Spring.
    // Em TDD, teste que a API rejeita requisições com name nulo ou vazio.
    @NotEmpty
    private String name;

    // Campo que representa a data de registro.
    // @NotEmpty: Garante que o campo não seja nulo nem vazio.
    // Sugestão: Substituir String por LocalDate para melhor manipulação de datas e adicionar validação de formato.
    // Em TDD, teste a validação de formato de data e rejeição de valores inválidos.
    @NotEmpty
    private String dateOfRegistration;

    // Campo que representa o código ou identificador de registro.
    // @NotEmpty: Garante que o campo não seja nulo nem vazio.
    // Sugestão: Adicionar @Size para limitar o tamanho e, se for único, testar unicidade no repositório.
    // Em TDD, teste que a API rejeita requisições com registration nulo ou vazio.
    @NotEmpty
    private String registration;
}