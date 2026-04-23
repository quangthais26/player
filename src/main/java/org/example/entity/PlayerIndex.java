package org.example.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "player_index")
@Data
public class PlayerIndex {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player player;

    @ManyToOne
    @JoinColumn(name = "index_id")
    private Indexer indexer;

    private Float value;
}