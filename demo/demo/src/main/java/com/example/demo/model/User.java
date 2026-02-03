package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity//mark the java class with a sql table
@Table(name="users")
@NoArgsConstructor //for jpa, hypernate
@Getter
@Setter
@AllArgsConstructor // for creating object
public class User {

    @Id //to represent primary key
    @GeneratedValue (strategy = GenerationType.IDENTITY) // to define how the  primary key should be generated
    private Long id;
    //@Column(name="username")// idhula data va name nu vanguvom ana @colum vachi oputput la colum name change agha
    private String Name;
    @Column(nullable = false,unique = true)//email confirm ah venum so not to be null so nullabble=false
    private String email;
    @JsonIgnore
    @Column(nullable = false)
    private String password;

    public Long getId() {

        return id;
    }

    public void setId(Long id) {

        this.id = id;
    }

    public String getName() {

        return Name;
    }

    public void setName(String name) {

        Name = name;
    }

    public String getEmail() {

        return email;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    public String getPassword() {

        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

