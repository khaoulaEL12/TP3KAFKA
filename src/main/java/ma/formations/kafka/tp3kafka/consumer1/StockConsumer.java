package ma.formations.kafka.tp3kafka.consumer1;

import lombok.extern.slf4j.Slf4j;
import ma.formations.kafka.tp3kafka.model.Commande;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
@Service
@Slf4j
public class StockConsumer {
    @KafkaListener(topics = "commandes", groupId = "stock-group"
    )
    public void recevoir(Commande commande) {
        log.info("Serveur Stock 1: {}", commande.getProduit());
    }
}
