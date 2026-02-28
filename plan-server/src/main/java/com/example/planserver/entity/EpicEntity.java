package com.example.planserver.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "epic")
public class EpicEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "business_area_id", nullable = false)
    private BusinessAreaEntity businessArea;

    @Column(nullable = false)
    private String name;

    private LocalDate dueDate;

    private String requirementsUrl;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    @OneToMany(mappedBy = "epic", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<WorkItemEntity> workItems = new ArrayList<>();

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public BusinessAreaEntity getBusinessArea() { return businessArea; }
    public void setBusinessArea(BusinessAreaEntity businessArea) { this.businessArea = businessArea; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public String getRequirementsUrl() { return requirementsUrl; }
    public void setRequirementsUrl(String requirementsUrl) { this.requirementsUrl = requirementsUrl; }

    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }

    public List<WorkItemEntity> getWorkItems() { return workItems; }
}
