package vincenzocalvaruso.SpringWeb_and_Data.entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.Random;

@Entity
@Table(name = "blogs")
@Getter
@Setter
@ToString
@NoArgsConstructor
public class Blog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String categoria;
    private String titolo;
    private String cover;
    private String contenuto;
    private int tempoDiLettura;
    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;

    public Blog(String categoria, String titolo, String contenuto, int tempoDiLettura, Author author) {
        this.id = new Random().nextLong(1, 10000);
        this.categoria = categoria;
        this.titolo = titolo;
        this.contenuto = contenuto;
        this.tempoDiLettura = tempoDiLettura;
        // Generazione automatica della cover
        this.cover = "https://picsum.photos/200/300";
        this.author = author;
    }
}