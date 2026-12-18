package domain.port;

import domain.model.Account;
import java.util.List;
import java.util.Optional;

public interface AccountRepository {
    Optional<Account> findById(String id);
    List<Account> findAll();
    Account save(Account account);
    void deleteById(String id);
}