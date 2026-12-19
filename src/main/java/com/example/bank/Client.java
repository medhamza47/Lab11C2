package com.example.bank;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
@Entity public class Client {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String nom;
 public String email;
 @OneToMany(mappedBy="client") public List<Compte> comptes=new ArrayList<>();
 public String getNom(){return nom;}
 public String getEmail(){return email;}
}

