package br.com.tr.meetup_manager.repository;

// Importação da entidade Registration, que é mapeada por este repositório.
import br.com.tr.meetup_manager.model.Registration;
// Importação para suportar o tipo Optional, usado para consultas que podem retornar null.
import java.util.Optional;
// Importação do Spring Data JPA, que fornece métodos padrão para operações CRUD.
import org.springframework.data.jpa.repository.JpaRepository;

// Interface que estende JpaRepository para operações CRUD na entidade Registration, usando Integer como tipo do ID.
// JpaRepository fornece métodos padrão como save(), findById(), delete(), etc.
// Em TDD, teste os métodos personalizados (existsByRegistration, findByRegistration) e operações CRUD padrão.
public interface RegistrationRepository extends JpaRepository<Registration, Integer> {

    // Método personalizado que verifica se existe um Registration com o valor especificado no campo "registration".
    // Retorna true se o registro existe, false caso contrário.
    // Em TDD, teste cenários com registros existentes e inexistentes.
    boolean existsByRegistration(String registration);

    // Método personalizado que busca um Registration pelo valor do campo "registration".
    // Retorna um Optional, permitindo tratamento seguro de casos onde o registro não existe.
    // Em TDD, teste casos em que o registro é encontrado e casos em que retorna Optional.empty().
    Optional<Registration> findByRegistration(String registrationAtrb);
}