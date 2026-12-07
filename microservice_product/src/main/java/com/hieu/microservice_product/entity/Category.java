package com.hieu.microservice_product.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UuidGenerator;

@Entity
@Getter
@Setter
@Table(name = "categories")
@SQLRestriction("is_deleted = false")
public class Category extends BaseEntity{

    @Id
    @GeneratedValue(generator = "uuid")
    @UuidGenerator
    private String id;

    private String name;

    @Column(name = "parent_id")
    private String parentId;
}
