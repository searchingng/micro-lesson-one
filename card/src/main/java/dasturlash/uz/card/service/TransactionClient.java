package dasturlash.uz.card.service;

import dasturlash.uz.card.dto.transaction.TransactionDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "transaction")
public interface TransactionClient {

    @GetMapping("/api/v1/transaction/card/{cardId}")
    ResponseEntity<Page<TransactionDTO>> getTransactionsByCardId(@PathVariable String cardId, Pageable pageable);

}
