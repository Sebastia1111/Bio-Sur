package cl.biosur.backend.repository;

import cl.biosur.backend.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {

    List<Report> findByStatus(String status);

    List<Report> findBySynced(Boolean synced);

    List<Report> findBySupervisorName(String supervisorName);
}
