package dasturlash.uz.transaction.service;

import dasturlash.uz.transaction.dto.card.CardDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "card")
public interface CardFeignClient {

    @GetMapping("/{id}")
    ResponseEntity<CardDTO> getCardById(@PathVariable String id);

}
