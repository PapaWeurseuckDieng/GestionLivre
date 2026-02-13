package sn.gestionlivres.entity;

import jakarta.persistence.*;
import lombok.*;
//
//@NoArgsConstructor
//@AllArgsConstructor
//@Data
@Entity
public class Livre {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    private String titre;
//    private Integer an;
//    private double prix;
//    @ManyToOne
////    @JoinColumn(name = "type_livre_id");
//    private TypeLivre typeLivre;
//

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String auteur;
    private Integer an;
    private double prix;

    @ManyToOne
    @JoinColumn(name = "type_livre_id")
    private TypeLivre typeLivre;

    public Livre() {
    }

    public Livre(String titre, String auteur, Integer an, double prix, TypeLivre typeLivre) {
        this.titre = titre;
        this.auteur = auteur;
        setAn(an);
        this.prix = prix;
        this.typeLivre = typeLivre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public Integer getAn() {
        return an;
    }

    public void setAn(Integer an) {
        if (an != null && an >= 1900 && an <= 2026) {
            this.an = an;
        }
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public TypeLivre getTypeLivre() {
        return typeLivre;
    }

    public void setTypeLivre(TypeLivre typeLivre) {
        this.typeLivre = typeLivre;
    }

}
