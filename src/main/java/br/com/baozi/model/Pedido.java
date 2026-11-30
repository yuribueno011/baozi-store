package br.com.baozi.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity
public class Pedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 public Long getId(){return id;}
 @NotNull @Column(name="clienteId", nullable=false) private Long clienteId;
 public Long getClienteId(){return clienteId;}
 public void setClienteId(Long value){this.clienteId=value;}
 @NotNull @Column(name="produtoId", nullable=false) private Long produtoId;
 public Long getProdutoId(){return produtoId;}
 public void setProdutoId(Long value){this.produtoId=value;}
 @NotNull @Positive @Column(nullable=false) private Integer quantidade;
 public Integer getQuantidade(){return quantidade;}
 public void setQuantidade(Integer value){this.quantidade=value;}
 @ManyToOne(optional=false) @JoinColumn(name="clienteId", insertable=false, updatable=false) @com.fasterxml.jackson.annotation.JsonIgnore private Cliente cliente;
 @ManyToOne(optional=false) @JoinColumn(name="produtoId", insertable=false, updatable=false) @com.fasterxml.jackson.annotation.JsonIgnore private Produto produto;
}
