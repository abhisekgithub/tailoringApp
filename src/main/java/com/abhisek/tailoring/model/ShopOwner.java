package com.abhisek.tailoring.model;

import com.abhisek.tailoring.seqgenerator.CustomSequenceGenerated;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder(toBuilder = true)
@Entity
@NoArgsConstructor
@DiscriminatorValue("OWNER")
public class ShopOwner extends ShopUser{
    @Id
    @CustomSequenceGenerated(sequenceName = "shop_user_seq", prefix = "OWN-", format = "%06d")
    private String shopUserId;

}
