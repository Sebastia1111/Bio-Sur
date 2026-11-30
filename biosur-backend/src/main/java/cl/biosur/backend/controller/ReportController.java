package cl.biosur.backend.controller;

import cl.biosur.backend.model.Report;
import cl.biosur.backend.repository.ReportRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportRepository reportRepository;

    public ReportController(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    // CRUD: Get All (Optionally filter by status or synced)
    @GetMapping
    public List<Report> getAllReports(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Boolean synced) {
        if (status != null) {
            return reportRepository.findByStatus(status);
        }
        if (synced != null) {
            return reportRepository.findBySynced(synced);
        }
        return reportRepository.findAll();
    }

    // CRUD: Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<Report> getReportById(@PathVariable Long id) {
        return reportRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // CRUD: Create
    @PostMapping
    public ResponseEntity<Report> createReport(@Valid @RequestBody Report report) {
        linkChildEntities(report);
        Report savedReport = reportRepository.save(report);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedReport);
    }

    // CRUD: Update
    @PutMapping("/{id}")
    public ResponseEntity<Report> updateReport(@PathVariable Long id, @Valid @RequestBody Report reportDetails) {
        return reportRepository.findById(id).map(existingReport -> {
            existingReport.setTitle(reportDetails.getTitle());
            existingReport.setDate(reportDetails.getDate());
            existingReport.setLatitude(reportDetails.getLatitude());
            existingReport.setLongitude(reportDetails.getLongitude());
            existingReport.setStatus(reportDetails.getStatus());
            existingReport.setSupervisorName(reportDetails.getSupervisorName());
            existingReport.setObservations(reportDetails.getObservations());
            if (reportDetails.getSynced() != null) {
                existingReport.setSynced(reportDetails.getSynced());
            }

            // Update child collections with proper back-references
            existingReport.setEquipment(reportDetails.getEquipment());
            existingReport.setMaterials(reportDetails.getMaterials());
            existingReport.setMedia(reportDetails.getMedia());
            existingReport.setPersonnel(reportDetails.getPersonnel());

            Report updatedReport = reportRepository.save(existingReport);
            return ResponseEntity.ok(updatedReport);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // CRUD: Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        if (reportRepository.existsById(id)) {
            reportRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private void linkChildEntities(Report report) {
        if (report.getEquipment() != null) {
            report.getEquipment().forEach(eq -> eq.setReport(report));
        }
        if (report.getMaterials() != null) {
            report.getMaterials().forEach(mat -> mat.setReport(report));
        }
        if (report.getMedia() != null) {
            report.getMedia().forEach(med -> med.setReport(report));
        }
        if (report.getPersonnel() != null) {
            report.getPersonnel().forEach(p -> p.setReport(report));
        }
    }
}
