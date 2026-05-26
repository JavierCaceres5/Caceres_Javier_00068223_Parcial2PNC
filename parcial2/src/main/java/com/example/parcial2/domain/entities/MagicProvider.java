package com.example.parcial2.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import com.example.parcial2.common.Type;
import java.util.UUID;

@Entity
@Table(name = "magic_provider")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MagicProvider {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private Type type;

    @Column(name = "active")
    private Boolean active;
}
