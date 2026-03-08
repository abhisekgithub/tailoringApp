package com.abhisek.tailoring.model;

import com.abhisek.tailoring.enums.UserType;
import com.abhisek.tailoring.seqgenerator.CustomSequenceGenerated;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@SuperBuilder(toBuilder = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "shop_users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE) // One table for all
@DiscriminatorColumn(name = "role", discriminatorType = DiscriminatorType.STRING )
public abstract class ShopUser extends BaseEntity {
    @Id
    @CustomSequenceGenerated(sequenceName = "shop_user_seq", prefix = "USER-", format = "%06d")
    private String shopUserId;

    private String userId;
    private String name;
    @Column(unique = true, nullable = false)
    private String email;
    private String phone;
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(name = "role", insertable = false, updatable = false)
    private UserType role;


}
