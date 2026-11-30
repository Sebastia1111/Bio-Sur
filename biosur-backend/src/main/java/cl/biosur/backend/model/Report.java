package cl.biosur.backend.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reports")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private LocalDateTime date;

    private Double latitude;

    private Double longitude;

    private String status;

    private String supervisorName;

    @Column(length = 2000)
    private String observations;

    private Boolean synced = false;

    @OneToMany(mappedBy = "report", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Equipment> equipment = new ArrayList<>();

    @OneToMany(mappedBy = "report", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Material> materials = new ArrayList<>();

    @OneToMany(mappedBy = "report", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Media> media = new ArrayList<>();

    @OneToMany(mappedBy = "report", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Personnel> personnel = new ArrayList<>();

    public Report() {
    }

    public Report(String title, LocalDateTime date, Double latitude, Double longitude, String status, String supervisorName, String observations, Boolean synced) {
        this.title = title;
        this.date = date;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = status;
        this.supervisorName = supervisorName;
        this.observations = observations;
        this.synced = synced != null ? synced : false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSupervisorName() {
        return supervisorName;
    }

    public void setSupervisorName(String supervisorName) {
        this.supervisorName = supervisorName;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public Boolean getSynced() {
        return synced;
    }

    public void setSynced(Boolean synced) {
        this.synced = synced;
    }

    public List<Equipment> getEquipment() {
        return equipment;
    }

    public void setEquipment(List<Equipment> equipment) {
        this.equipment.clear();
        if (equipment != null) {
            equipment.forEach(this::addEquipment);
        }
    }

    public void addEquipment(Equipment item) {
        if (item != null) {
            this.equipment.add(item);
            item.setReport(this);
        }
    }

    public void removeEquipment(Equipment item) {
        if (item != null) {
            this.equipment.remove(item);
            item.setReport(null);
        }
    }

    public List<Material> getMaterials() {
        return materials;
    }

    public void setMaterials(List<Material> materials) {
        this.materials.clear();
        if (materials != null) {
            materials.forEach(this::addMaterial);
        }
    }

    public void addMaterial(Material item) {
        if (item != null) {
            this.materials.add(item);
            item.setReport(this);
        }
    }

    public void removeMaterial(Material item) {
        if (item != null) {
            this.materials.remove(item);
            item.setReport(null);
        }
    }

    public List<Media> getMedia() {
        return media;
    }

    public void setMedia(List<Media> media) {
        this.media.clear();
        if (media != null) {
            media.forEach(this::addMedia);
        }
    }

    public void addMedia(Media item) {
        if (item != null) {
            this.media.add(item);
            item.setReport(this);
        }
    }

    public void removeMedia(Media item) {
        if (item != null) {
            this.media.remove(item);
            item.setReport(null);
        }
    }

    public List<Personnel> getPersonnel() {
        return personnel;
    }

    public void setPersonnel(List<Personnel> personnel) {
        this.personnel.clear();
        if (personnel != null) {
            personnel.forEach(this::addPersonnel);
        }
    }

    public void addPersonnel(Personnel item) {
        if (item != null) {
            this.personnel.add(item);
            item.setReport(this);
        }
    }

    public void removePersonnel(Personnel item) {
        if (item != null) {
            this.personnel.remove(item);
            item.setReport(null);
        }
    }
}
