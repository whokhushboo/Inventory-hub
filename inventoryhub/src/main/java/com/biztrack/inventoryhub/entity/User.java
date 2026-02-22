package com.biztrack.inventoryhub.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@ToString
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique=true )
    private String username;

    @Column(unique = true)
    private String email;

    private String password;

    private String role;

    private boolean isActive =true;

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {   //setter
        isActive = active;
    }

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
