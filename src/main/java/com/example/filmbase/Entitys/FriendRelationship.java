package com.example.filmbase.Entitys;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class FriendRelationship {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @ManyToOne
    @JoinColumn(name = "usersone_id")
    private User usersone;

    @ManyToOne
    @JoinColumn(name = "userstwo_id")
    private User userstwo;
}
