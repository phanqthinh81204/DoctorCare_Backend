package com.doctorcare.backend.common.entity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.annotation.LastModifiedDate;
import java.time.LocalDateTime;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter @Setter

public abstract class BaseEntity {
@Id
@GeneratedValue(strategy=GenerationType.UUID)
private String id;

@CreatedDate
@Column(updatable = false)
private LocalDateTime createdDate;

@LastModifiedDate
private LocalDateTime updatedAt;

@Column(columnDefinition = "boolean default false")
    private boolean deleted = false;

}
