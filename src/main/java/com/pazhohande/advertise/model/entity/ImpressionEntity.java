package com.pazhohande.advertise.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Table(name = "impression")
@Setter
@Getter
public class ImpressionEntity extends BaseEntity {

    @Column(nullable = false)
    private Integer appId;

    @Column
    private String countryCode;

    @Column(nullable = false)
    private Integer advertiserId;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "impression", cascade = CascadeType.ALL)
    private Set<ClickEntity> clicks;

    @Transient
    private double revenuePerImpressions;
}
