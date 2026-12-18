package domain.port;

import java.util.Optional;

public interface IdempotencyKeyRepository {
    boolean existsById(String idempotencyKey);
    void save(String idempotencyKey);
}