package com.example.filmbase.Entitys;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String login;
    private String password;
    private String email;

    private boolean showforaddfr;
    private boolean showotherfilms;

    @JsonIgnore
    @OneToMany(mappedBy = "users")
    private Set<CinemaUser> cinemaUsers;

    @JsonIgnore
    @OneToMany(mappedBy = "usersone")
    private Set<FriendRelationship> friendRelationshipsOne;

    @JsonIgnore
    @OneToMany(mappedBy = "userstwo")
    private Set<FriendRelationship> friendRelationshipsTwo;
}
