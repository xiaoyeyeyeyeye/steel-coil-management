package org.example.repository;

import org.example.entity.PositionUpdateLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PositionUpdateLogRepository extends JpaRepository<PositionUpdateLog, Long> {
}
