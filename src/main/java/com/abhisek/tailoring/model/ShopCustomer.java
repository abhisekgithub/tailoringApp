package com.abhisek.tailoring.model;

import com.abhisek.tailoring.seqgenerator.CustomSequenceGenerated;
import jakarta.persistence.*;
import lombok.experimental.SuperBuilder;

@SuperBuilder(toBuilder = true)
@Entity
@DiscriminatorValue("CUSTOMER")
public class ShopCustomer extends ShopUser{
    @Id
    @CustomSequenceGenerated(sequenceName = "shop_user_seq", prefix = "CUS-", format = "%06d")
    private String shopUserId;
}
