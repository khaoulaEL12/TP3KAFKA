package ma.formations.kafka.tp3kafka.model;

import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Commande {
    private String id;
    private String produit;
    private Integer quantite;
}
