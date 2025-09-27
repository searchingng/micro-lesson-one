package dasturlash.uz.card.dto;

import dasturlash.uz.card.dto.transaction.TransactionDTO;
import dasturlash.uz.card.entity.CardEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class CardDetailDTO extends CardDTO {

    private List<TransactionDTO> transactions;

    public static CardDetailDTO newInstance(CardEntity card, List<TransactionDTO> transactions) {
        CardDetailDTO dto = new CardDetailDTO();
        dto.setId(card.getId());
        dto.setPhoneNumber(card.getPhoneNumber());
        dto.setCardNumber(card.getCardNumber());
        dto.setAmount(card.getAmount());
        dto.setOwnerId(card.getOwnerId());
        dto.setStatus(card.getStatus());
        dto.setTransactions(transactions);
        return dto;
    }

}
