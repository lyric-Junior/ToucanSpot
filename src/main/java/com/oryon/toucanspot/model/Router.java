package com.oryon.toucanspot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "routers")
public class Router {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID router;

    @Getter @Setter
    @NotBlank
    @Size(max = 20)
    private String name;

    @Getter @Setter
    @Pattern(
            regexp = "^([0-9A-Fa-f]{2}:){5}[0-9A-Fa-f]{2}$",
            message = "MAC Address inválido"
    )
    @Column(name = "mac_address", length = 17)
    private String macAddress;




}
