package com.abhisek.tailoring.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.List;

@Data
@Entity
@SuperBuilder
@NoArgsConstructor
public class TailoredSkill extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long skillId;
    private String name;
    private Boolean isActive;
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product relatedProduct;
    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private ShopOwner addedBy;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(name = "worker_skill_map",
            joinColumns = @JoinColumn(name = "skill_id"),
            inverseJoinColumns = @JoinColumn(name = "worker_id",
            nullable = true)
    )
    private List<ShopWorker> workers;

}
