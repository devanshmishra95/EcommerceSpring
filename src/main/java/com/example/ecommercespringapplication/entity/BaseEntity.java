package com.example.ecommercespringapplication.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor


public class BaseEntity {
    @Id//JPA IS SAYING THIS WHATEVER TABLE YOU ARE GENERATING ID IS YOUR PRIMARY ID
    @GeneratedValue(strategy = GenerationType.IDENTITY)//PRIMARY KEY THAT YOU ARE USING//GENERATEDVALUE USSE AUTOINCREMENT KARDEGA
    private long id;
    @CreatedDate//ISME HAM DEFINE KARTE H HAMARA DB KAISA DEKHEGA
    @Column(nullable = false, updatable = false)
    private Instant createdAt;
    @LastModifiedDate
    @Column(nullable = false)
    private Instant updatedAt;
    @PrePersist
    public void onCreate(){
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;

    }
    @PreUpdate
    public void onUpdate(){
        this.updatedAt = Instant.now();
    }

}
