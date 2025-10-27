package br.com.tr.meetup_manager.exception;

// @class BusinessException: Uma exceção personalizada que estende RuntimeException, usada para representar erros de negócio.
// Útil para sinalizar condições específicas da lógica da aplicação 
public class BusinessException extends RuntimeException {

    // Construtor que aceita uma mensagem de erro, passada para o construtor da superclasse RuntimeException.
    // A mensagem descreve o motivo do erro de negócio, facilitando depuração e feedback ao usuário.
    // Em TDD, teste que a exceção é lançada com a mensagem correta em cenários de erro (ex.: tentativa de criar um Meetup inválido).
    public BusinessException(String s) {
        super(s);
    }
}