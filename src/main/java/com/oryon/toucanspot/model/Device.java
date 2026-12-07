package com.oryon.toucanspot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "devices")
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID id;

    @NotBlank
    @Getter @Setter
    @Size(max = 20)
    private String name;


    @Getter @Setter
    @Size(max = 40)
    private String comment;

    @Getter @Setter
    @Pattern(
            regexp = "^([0-9A-Fa-f]{2}:){5}[0-9A-Fa-f]{2}$",
            message = "MAC Address inválido"
    )
    @Column(name = "mac_address", length = 17)
    private String macAddress;

    @Pattern(
            regexp = "^(?:(?:25[0-5]|2[0-4]\\d|1?\\d?\\d)(?:\\.(?:25[0-5]|2[0-4]\\d|1?\\d?\\d)){3}|(?:[0-9a-fA-F]{0,4}:){2,7}[0-9a-fA-F]{0,4})$",
            message = "Endereço IP inválido"
    )
    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Getter
    @CreationTimestamp(source = SourceType.DB)
    private Timestamp createdAt;

    @Getter
    @UpdateTimestamp(source = SourceType.DB)
    private Timestamp updatedAt;

    @Getter @Setter
    private LocalDateTime deletedAt;

}
