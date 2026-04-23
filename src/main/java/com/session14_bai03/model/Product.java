package com.session14_bai03.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Product {

    @Id
    private Long id;

    private int stock;

    @Version
    private int version;

}
