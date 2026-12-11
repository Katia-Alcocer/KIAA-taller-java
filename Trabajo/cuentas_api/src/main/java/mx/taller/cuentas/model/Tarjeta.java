package mx.taller.cuentas.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "tarjetas")
public class Tarjeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;

    private String tipo;

    @Column(precision = 15, scale = 2)
    private BigDecimal limite;

    public Tarjeta(String numero, String tipo, BigDecimal limite) {
        this.numero = numero;
        this.tipo = tipo;
        this.limite = limite;
    }

    public void setId(Long id) {
        this.id = id;
    }
}