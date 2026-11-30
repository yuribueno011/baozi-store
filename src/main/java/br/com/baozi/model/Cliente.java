package br.com.baozi.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity
public class Cliente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 public Long getId(){return id;}
 @NotBlank @Column(nullable=false) private String nome;
 public String getNome(){return nome;}
 public void setNome(String value){this.nome=value;}
 @NotNull @Column(nullable=false) private LocalDate clienteDesde;
 public LocalDate getClienteDesde(){return clienteDesde;}
 public void setClienteDesde(LocalDate value){this.clienteDesde=value;}
}
