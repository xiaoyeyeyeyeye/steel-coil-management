package org.example.repository;

import org.example.entity.QrCodePrintLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QrCodePrintLogRepository extends JpaRepository<QrCodePrintLog, Long> {
}
