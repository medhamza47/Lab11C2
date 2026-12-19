package com.example.bank;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity public class Compte {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public BigDecimal solde;
 public LocalDate dateCreation=LocalDate.now();
 @Enumerated(EnumType.STRING) public TypeCompte type;
 @ManyToOne @JoinColumn(name="client_id") public Client client;
 public BigDecimal getSolde(){return solde;}
 public TypeCompte getType(){return type;}
}

