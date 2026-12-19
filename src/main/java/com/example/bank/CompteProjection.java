package com.example.bank;
import org.springframework.data.rest.core.config.Projection;
import java.math.BigDecimal;
@Projection(name="compteDetails",types=Compte.class)
public interface CompteProjection { BigDecimal getSolde(); TypeCompte getType(); }

