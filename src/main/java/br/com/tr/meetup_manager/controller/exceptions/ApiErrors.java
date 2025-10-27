package br.com.tr.meetup_manager.controller.exceptions;

// Importação para ArrayList, usado para armazenar a lista de erros dinamicamente.
import java.util.ArrayList;
// Importação para Arrays, usado para criar listas a partir de mensagens de erro únicas.
import java.util.Arrays;
// Importação para List, o tipo retornado pelo método getErrors().
import java.util.List;
// Importações do Spring para manipulação de erros de validação e exceções.
import org.springframework.validation.BindingResult;
import org.springframework.web.server.ResponseStatusException;
// Importação da exceção de negócio personalizada do projeto.
import br.com.tr.meetup_manager.exception.BusinessException;

// Classe ApiErrors: Responsável por formatar mensagens de erro para respostas de API.
// Encapsula uma lista de erros para fornecer feedback ao cliente em caso de falhas (ex.: validações, erros de negócio).
public class ApiErrors {

    // Campo que armazena a lista de mensagens de erro.
    // Declarado como final para garantir imutabilidade após a inicialização no construtor.
    // Em TDD, teste que a lista é inicializada corretamente e contém as mensagens esperadas.
    private final List<String> errors;

    // Construtor que recebe um BindingResult, usado para erros de validação (ex.: MethodArgumentNotValidException).
    // Extrai todas as mensagens de erro do BindingResult e as adiciona à lista errors.
    // Em TDD, teste que todas as mensagens de erro de validação são corretamente extraídas e armazenadas.
    public ApiErrors(BindingResult bindingResult) {
        this.errors = new ArrayList<>();
        bindingResult.getAllErrors()
                .forEach(error -> this.errors.add(error.getDefaultMessage()));
    }

    // Construtor que recebe uma BusinessException, usada para erros de negócio personalizados.
    // Converte a mensagem da exceção em uma lista com um único elemento.
    // Em TDD, teste que a mensagem da BusinessException é corretamente armazenada na lista errors.
    public ApiErrors(BusinessException e) {
        this.errors = Arrays.asList(e.getMessage());
    }

    // Construtor que recebe uma ResponseStatusException, usada para erros genéricos com status HTTP específicos.
    // Converte o motivo (reason) da exceção em uma lista com um único elemento.
    // Em TDD, teste que o motivo da ResponseStatusException é corretamente armazenado na lista errors.
    public ApiErrors(ResponseStatusException e) {
        this.errors = Arrays.asList(e.getReason());
    }

    // Método getter para a lista de erros.
    // Retorna a lista imutável de mensagens de erro para uso na resposta da API.
    // Em TDD, teste que o método retorna a lista correta e que ela não pode ser modificada externamente.
    public List<String> getErrors() {
        return errors;
    }
}