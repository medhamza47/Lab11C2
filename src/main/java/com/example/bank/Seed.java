package com.example.bank;
import org.springframework.context.annotation.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.rest.core.config.RepositoryRestConfigurer;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import java.math.BigDecimal;
@Configuration public class Seed implements RepositoryRestConfigurer {
 @Override public void configureRepositoryRestConfiguration(RepositoryRestConfiguration c,CorsRegistry cors){c.exposeIdsFor(Client.class,Compte.class);}
 @Bean CommandLineRunner seed(ClientRepository clients,CompteRepository comptes){return args->{
  if(clients.count()>0)return;
  Client a=new Client();a.nom="Amal";a.email="amal@example.com";clients.save(a);
  Client b=new Client();b.nom="Ali";b.email="ali@example.com";clients.save(b);
  for(Client c:new Client[]{a,a,b}){Compte x=new Compte();x.client=c;x.solde=new BigDecimal("1500.00");x.type=c==b?TypeCompte.EPARGNE:TypeCompte.COURANT;comptes.save(x);}
 };}
}

