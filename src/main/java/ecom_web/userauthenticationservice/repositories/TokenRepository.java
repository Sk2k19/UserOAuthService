package ecom_web.userauthenticationservice.repositories;

import ecom_web.userauthenticationservice.models.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {
    Optional<Token> findByValueAndIsDeletedFalseAndExpiresAtAfter(String value, Date currentDate);
    Token save(Token token);
}
