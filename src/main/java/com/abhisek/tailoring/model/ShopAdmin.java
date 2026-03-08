package com.abhisek.tailoring.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.experimental.SuperBuilder;

@Entity
@SuperBuilder(toBuilder = true)
@DiscriminatorValue("ADMIN")
public class ShopAdmin extends ShopUser{
}
