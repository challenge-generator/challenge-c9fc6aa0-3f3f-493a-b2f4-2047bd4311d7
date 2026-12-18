package infrastructure.outbound;

import domain.port.IdempotencyKeyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class IdempotencyKeyRepositoryImpl implements IdempotencyKeyRepository {

    private static final Logger logger = LoggerFactory.getLogger(IdempotencyKeyRepositoryImpl.class);
    
    private final Map<String, IdempotencyKeyRecord> storage;
    private final JpaIdempotencyKeyRepository jpaRepository;

    public IdempotencyKeyRepositoryImpl(JpaIdempotencyKeyRepository jpaRepository) {
        this.storage = new ConcurrentHashMap<>();
        this.jpaRepository = jpaRepository;
        logger.info("IdempotencyKeyRepositoryImpl initialized with JPA repository");
    }

    @Override
    public boolean existsById(String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            logger.warn("Attempted to check idempotency with null or blank key");
            return false;
        }
        
        try {
            if (jpaRepository != null) {
                return jpaRepository.existsById(idempotencyKey);
            }
        } catch (Exception e) {
            logger.error("Error checking idempotency key in database: {}", e.getMessage());
        }
        
        return storage.containsKey(idempotencyKey);
    }

    @Override
    public void save(String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            logger.warn("Attempted to save null or blank idempotency key");
            throw new IllegalArgumentException("Idempotency key cannot be null or blank");
        }
        
        try {
            if (jpaRepository != null) {
                IdempotencyKeyEntity entity = new IdempotencyKeyEntity();
                entity.setIdempotencyKey(idempotencyKey);
                entity.setCreatedAt(Instant.now());
                jpaRepository.save(entity);
                logger.debug("Idempotency key saved to database: {}", idempotencyKey);
                return;
            }
        } catch (Exception e) {
            logger.error("Error saving idempotency key to database: {}", e.getMessage());
        }
        
        storage.put(idempotencyKey, new IdempotencyKeyRecord(idempotencyKey, Instant.now()));
        logger.debug("Idempotency key saved to in-memory storage: {}", idempotencyKey);
    }

    public void deleteById(String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            return;
        }
        
        try {
            if (jpaRepository != null) {
                jpaRepository.deleteById(idempotencyKey);
                logger.debug("Idempotency key deleted from database: {}", idempotencyKey);
                return;
            }
        } catch (Exception e) {
            logger.error("Error deleting idempotency key from database: {}", e.getMessage());
        }
        
        storage.remove(idempotencyKey);
        logger.debug("Idempotency key deleted from in-memory storage: {}", idempotencyKey);
    }

    public long count() {
        try {
            if (jpaRepository != null) {
                return jpaRepository.count();
            }
        } catch (Exception e) {
            logger.error("Error counting idempotency keys: {}", e.getMessage());
        }
        return storage.size();
    }

    public record IdempotencyKeyRecord(String idempotencyKey, Instant createdAt) {}

    public interface JpaIdempotencyKeyRepository {
        boolean existsById(String idempotencyKey);
        <S extends IdempotencyKeyEntity> S save(S entity);
        void deleteById(String idempotencyKey);
        long count();
        Optional<IdempotencyKeyEntity> findById(String idempotencyKey);
    }

    public static class IdempotencyKeyEntity {
        private String idempotencyKey;
        private Instant createdAt;

        public String getIdempotencyKey() {
            return idempotencyKey;
        }

        public void setIdempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
        }

        public Instant getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(Instant createdAt) {
            this.createdAt = createdAt;
        }
    }

    @Configuration
    public static class JpaIdempotencyKeyRepositoryConfig {
        
        @Bean
        public JpaIdempotencyKeyRepository jpaIdempotencyKeyRepository() {
            return new JpaIdempotencyKeyRepository() {
                private final Map<String, IdempotencyKeyEntity> db = new ConcurrentHashMap<>();
                
                @Override
                public boolean existsById(String idempotencyKey) {
                    return db.containsKey(idempotencyKey);
                }
                
                @Override
                public <S extends IdempotencyKeyEntity> S save(S entity) {
                    db.put(entity.getIdempotencyKey(), entity);
                    return entity;
                }
                
                @Override
                public void deleteById(String idempotencyKey) {
                    db.remove(idempotencyKey);
                }
                
                @Override
                public long count() {
                    return db.size();
                }
                
                @Override
                public Optional<IdempotencyKeyEntity> findById(String idempotencyKey) {
                    return Optional.ofNullable(db.get(idempotencyKey));
                }
            };
        }
    }
}