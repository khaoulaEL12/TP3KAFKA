package ma.formations.kafka.tp3kafka.producer;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.formations.kafka.tp3kafka.model.Commande;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CommandeProducer {

    private final KafkaTemplate<String, Commande> kafkaTemplate;
    public void envoyerCommande(Commande commande) {
        kafkaTemplate.send(
                "commandes",
                commande.getId(),
                commande );

        log.info("Commande envoyée : {}", commande);} }
