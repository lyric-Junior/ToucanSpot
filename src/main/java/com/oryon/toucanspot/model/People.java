package com.oryon.toucanspot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "peoples")
public class People {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID id;

    @Getter @Setter
    private String name;

    @Pattern(
            regexp = "^(\\+55\\s?)?(\\(?\\d{2}\\)?\\s?)?9?\\d{4}-?\\d{4}$",
            message = "Número de telefone inválido"
    )
    @Column(name = "phone", length = 20)
    private String phone;

    @Pattern(
            regexp = "^([0-9A-Fa-f]{2}:){5}[0-9A-Fa-f]{2}$",
            message = "MAC Address inválido"
    )
    @Column(name = "mac_address", length = 17)
    private String macAddress;

}
