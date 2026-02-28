package com.example.planserver.entity;

import com.example.planserver.dto.Status;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(
    name = "work_item_progress",
    uniqueConstraints = @UniqueConstraint(columnNames = {"work_item_id", "dimension_key"})
)
public class WorkItemProgressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "work_item_id", nullable = false)
    private WorkItemEntity workItem;

    @Column(nullable = false)
    private String dimensionKey;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Integer doneCount;
    private Integer totalCount;
    private String linkUrl;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public WorkItemEntity getWorkItem() { return workItem; }
    public void setWorkItem(WorkItemEntity workItem) { this.workItem = workItem; }

    public String getDimensionKey() { return dimensionKey; }
    public void setDimensionKey(String dimensionKey) { this.dimensionKey = dimensionKey; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public Integer getDoneCount() { return doneCount; }
    public void setDoneCount(Integer doneCount) { this.doneCount = doneCount; }

    public Integer getTotalCount() { return totalCount; }
    public void setTotalCount(Integer totalCount) { this.totalCount = totalCount; }

    public String getLinkUrl() { return linkUrl; }
    public void setLinkUrl(String linkUrl) { this.linkUrl = linkUrl; }
}
