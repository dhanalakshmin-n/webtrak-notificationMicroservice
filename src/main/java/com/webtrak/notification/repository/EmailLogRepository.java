package com.webtrak.notification.repository;

import com.webtrak.notification.entity.EmailLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailLogRepository extends JpaRepository<EmailLog, Long> {

    List<EmailLog> findByRecipient(String recipient);

    List<EmailLog> findByStatus(String status);
}
