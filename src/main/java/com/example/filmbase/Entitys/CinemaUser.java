package com.example.filmbase.Entitys;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class CinemaUser {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @ManyToOne
    @JoinColumn(name = "cinemas_id")
    private Cinema cinemas;

    @ManyToOne
    @JoinColumn(name = "users_id")
    private User users;

    private String statuscinema;
    private int ratinguser;
}
