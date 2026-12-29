package com.example.entities;

import com.example.repository.Identifiable;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.example.enums.Role;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User implements Identifiable {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private Role role;
}
