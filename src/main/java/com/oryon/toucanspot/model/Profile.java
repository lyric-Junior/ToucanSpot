package com.oryon.toucanspot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "profiles")
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;

    @Getter @Setter
    @Column(nullable = false)
    @Size(max = 20)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @Getter @Setter
    private Router router;

    @Getter @Setter
    @CreationTimestamp(source = SourceType.DB)
    private Timestamp createdAt;

    @Getter @Setter
    @Column(name = "initial_time", nullable = false)
    private LocalDateTime initial_time;

    @Getter @Setter
    @Column(name = "final_time", nullable = false)
    private LocalDateTime final_time;

    @Getter @Setter
    @UpdateTimestamp(source = SourceType.DB)
    private Timestamp updatedAt;

    @Getter @Setter
    private boolean active;
}
