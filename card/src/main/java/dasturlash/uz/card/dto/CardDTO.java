package dasturlash.uz.card.dto;

import dasturlash.uz.card.entity.CardEntity;
import dasturlash.uz.card.enums.CardStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CardDTO {
    protected String id;
    protected String phoneNumber;
    protected String cardNumber;
    protected Long amount = 0l;
    protected String ownerId; // profileId
    protected CardStatus status;

    public static CardDTO fromEntity(CardEntity card) {
        CardDTO dto = new CardDTO();
        dto.setId(card.getId());
        dto.setPhoneNumber(card.getPhoneNumber());
        dto.setCardNumber(card.getCardNumber());
        dto.setAmount(card.getAmount());
        dto.setOwnerId(card.getOwnerId());
        dto.setStatus(card.getStatus());
        return dto;
    }
}
