package com.pazhohande.advertise.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "click")
@Setter
@Getter
public class ClickEntity extends BaseEntity{

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "impression_id", nullable = false, insertable = false, updatable = false)
    private ImpressionEntity impression;
    @Column(name = "impression_id")
    private String impressionId;

    @Column(nullable = false)
    private Double revenue;
}
