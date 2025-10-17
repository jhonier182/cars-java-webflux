package com.example.demo.repository.entity;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder
@Table("car")
public class CarEntity {

    @Id
    Integer id;

    String brand;

    Integer kilowatt;
}
