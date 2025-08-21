package com.swapthings.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название товара обязательно")
    private String name;

    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User owner;
}