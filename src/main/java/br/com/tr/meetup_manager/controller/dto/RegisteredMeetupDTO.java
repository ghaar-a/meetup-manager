package br.com.tr.meetup_manager.controller.dto;

// Importações do Lombok para reduzir boilerplate: @Data gera getters, setters, toString, equals e hashCode;
// @NoArgsConstructor e @AllArgsConstructor criam construtores; @Builder permite o padrão Builder.
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Builder: Permite criar objetos usando o padrão Builder, facilitando a construção de instâncias em testes.
@Builder
// @AllArgsConstructor: Cria um construtor com todos os campos, útil para inicialização direta.
@AllArgsConstructor
// @NoArgsConstructor: Cria um construtor vazio, necessário para desserialização JSON.
@NoArgsConstructor
// @Data: Gera automaticamente métodos getters, setters, toString, equals e hashCode via Lombok.
// Em TDD, teste que o campo registered é corretamente mapeado para respostas da API.
@Data
public class RegisteredMeetupDTO {

    // Campo que indica se o Meetup está registrado (true/false).
    // Mapeia o campo "registered" da entidade Meetup.
    // Sugestão: Adicionar @NotNull para garantir que o campo não seja nulo, já que é um estado crítico.
    // Em TDD, teste que a API retorna valores válidos (true/false) e rejeita nulos, se aplicável.
    private Boolean registered;
}