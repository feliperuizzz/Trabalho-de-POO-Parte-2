package br.com.felipepoo.spring.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "livros")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "autor")
    private String autor;

    @Column(name = "codigo", unique = true)
    private String codigoIsbn;

    @Column(name = "preco")
    private Double preco;

    @Column(name = "anoPublicacao")
    private LocalDate anoPublicacao;
}
