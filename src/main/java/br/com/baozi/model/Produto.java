package br.com.baozi.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity
public class Produto {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 public Long getId(){return id;}
 @NotBlank @Column(nullable=false) private String nome;
 public String getNome(){return nome;}
 public void setNome(String value){this.nome=value;}
 @NotNull @Positive @Column(nullable=false) private BigDecimal preco;
 public BigDecimal getPreco(){return preco;}
 public void setPreco(BigDecimal value){this.preco=value;}
 @NotNull @Column(nullable=false) private Boolean estoque;
 public Boolean getEstoque(){return estoque;}
 public void setEstoque(Boolean value){this.estoque=value;}
}
