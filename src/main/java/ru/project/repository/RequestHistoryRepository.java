package ru.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.project.model.RequestHistory;

import java.util.List;
import java.util.UUID;

@Repository
public interface RequestHistoryRepository extends JpaRepository<RequestHistory, UUID> {

    boolean existsByIdempotencyKey(String idempotencyKey);

    List<RequestHistory> findByRequestIdOrderByChangeDatetimeDesc(UUID requestId);
}
