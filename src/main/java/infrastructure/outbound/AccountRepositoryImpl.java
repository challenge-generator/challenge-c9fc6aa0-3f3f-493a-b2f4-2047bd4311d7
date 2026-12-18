// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.outbound;

import domain.model.Account;
import domain.port.AccountRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface JpaAccountRepository extends JpaRepository<Account, String> {}

@Repository
public class AccountRepositoryImpl implements AccountRepository {

    private final JpaAccountRepository jpaRepository;

    public AccountRepositoryImpl(JpaAccountRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Account> findById(String id) {
      throw new UnsupportedOperationException("TODO(reto): findById");
    }

    @Override
    public Account save(Account account) {
      throw new UnsupportedOperationException("TODO(reto): save");
    }

    @Override
    public void deleteById(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteById");
    }
}