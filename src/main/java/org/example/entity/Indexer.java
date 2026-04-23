package org.example.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "indexer")
@Data
public class Indexer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "index_id")
    private Integer indexId;

    private String name;

    @Column(name = "valueMin")
    private Float valueMin;

    @Column(name = "valueMax")
    private Float valueMax;
}