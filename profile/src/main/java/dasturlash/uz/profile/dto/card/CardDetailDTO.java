package dasturlash.uz.profile.dto.card;

import dasturlash.uz.profile.dto.transaction.TransactionDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class CardDetailDTO extends CardDTO {

    private List<TransactionDTO> transactions;

}
