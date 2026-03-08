package com.abhisek.tailoring.model;

import com.abhisek.tailoring.seqgenerator.CustomSequenceGenerated;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@DiscriminatorValue("WORKER")
@NoArgsConstructor
@AllArgsConstructor
@Data
@SuperBuilder
public class ShopWorker extends ShopUser{
    @Id
    @CustomSequenceGenerated(sequenceName = "shop_user_seq", prefix = "WOR-", format = "%06d")
    private String shopUserId;

    @ManyToMany(mappedBy = "workers", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<TailoredSkill> skills;
}
