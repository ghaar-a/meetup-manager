package br.com.tr.meetup_manager.controller.dto;

// Importações do Lombok para reduzir boilerplate: @Data gera getters, setters, toString, equals e hashCode;
// @NoArgsConstructor e @AllArgsConstructor criam construtores; @Builder permite o padrão Builder.
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Data: Gera automaticamente métodos getters, setters, toString, equals e hashCode via Lombok.
// Útil para DTOs de filtro, mas em TDD, teste equals para garantir comparações corretas em filtros.
@Data
// @AllArgsConstructor: Cria um construtor com todos os campos, útil para inicialização direta em testes.
@AllArgsConstructor
// @NoArgsConstructor: Cria um construtor vazio, necessário para desserialização JSON.
@NoArgsConstructor
// @Builder: Permite criar objetos usando o padrão Builder, facilitando a construção de filtros em testes.
@Builder
public class MeetupFilterDTO {

    // Campo usado para filtrar Meetups por um atributo de registro (ex.: código de registro).
    // Sugestão: Renomear para "registrationCode" para maior clareza e consistência com a entidade Registration.
    // Em TDD, teste que o filtro retorna resultados corretos para valores válidos e inválidos.
    private String registration;

    // Campo usado para filtrar Meetups pelo nome ou descrição do evento.
    // Sugestão: Adicionar anotações como @NotEmpty se o campo for obrigatório em alguns cenários.
    // Em TDD, teste filtros por event, incluindo buscas parciais (ex.: LIKE no banco).
    private String event;
}