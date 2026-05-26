package com.example.parcial2.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import com.example.parcial2.common.Type;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "magic_article")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MagicArticle {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private Type type;
    
    @Column(name = "price")
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "provider_id")
    private MagicProvider provider;

}
