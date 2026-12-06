package dev.afonsoribeiro.betterlifeapi.user;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name="external_id", unique = true, nullable = false)
    private String externalId;

    @Column(nullable = false)
    private String email;

    protected User(){}

    public User(String externalId, String email) {
        this.externalId = externalId;
        this.email = email;
    }

    public UUID getId() {
        return id;
    }

}
