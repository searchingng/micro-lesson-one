package dasturlash.uz.card.service;

import dasturlash.uz.card.dto.CardCreateDTO;
import dasturlash.uz.card.dto.CardDTO;
import dasturlash.uz.card.dto.CardDetailDTO;
import dasturlash.uz.card.dto.transaction.TransactionDTO;
import dasturlash.uz.card.entity.CardEntity;
import dasturlash.uz.card.enums.CardStatus;
import dasturlash.uz.card.repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
@Service
public class CardService {

    @Autowired
    private CardRepository cardRepository;
    @Autowired
    private TransactionClient transactionClient;

    public CardDTO createCard(CardCreateDTO createDTO) {
        CardEntity card = new CardEntity();
        card.setPhoneNumber(createDTO.getPhoneNumber());
        card.setAmount(createDTO.getAmount() != null ? createDTO.getAmount() : 0L);
        card.setOwnerId(createDTO.getOwnerId());
        card.setStatus(CardStatus.ACTIVE);
        card.setCardNumber(generateCardNumber());
        card.setCreatedAt(LocalDateTime.now());

        CardEntity savedCard = cardRepository.save(card);
        return CardDTO.fromEntity(savedCard);
    }

    public Optional<CardDTO> getCardById(String id) {
        return cardRepository.findById(id)
                .map(CardDTO::fromEntity);
    }

    public Optional<CardDetailDTO> getCardDetailById(String id) {
        var responseTr = transactionClient.getTransactionsByCardId(id, PageRequest.of(0, 5));
        var transactions = responseTr.getStatusCode().is2xxSuccessful() && responseTr.hasBody() ?
                responseTr.getBody().getContent() : new ArrayList<TransactionDTO>();

        return cardRepository.findById(id)
                .map(e -> CardDetailDTO.newInstance(e, transactions));
    }

    public List<CardDTO> getAllCards() {
        return cardRepository.findAll()
                .stream()
                .map(CardDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<CardDTO> getCardsByOwnerId(String ownerId) {
        return cardRepository.findByOwnerId(ownerId)
                .stream()
                .map(CardDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<CardDTO> getCardsByPhoneNumber(String phoneNumber) {
        return cardRepository.findByPhoneNumber(phoneNumber)
                .stream()
                .map(CardDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public Optional<CardDTO> updateCard(String id, CardCreateDTO updateDTO) {
        return cardRepository.findById(id)
                .map(card -> {
                    card.setPhoneNumber(updateDTO.getPhoneNumber());
                    card.setAmount(updateDTO.getAmount() != null ? updateDTO.getAmount() : 0L);
                    card.setOwnerId(updateDTO.getOwnerId());
                    return CardDTO.fromEntity(cardRepository.save(card));
                });
    }

    public Optional<CardDTO> updateCardStatus(String id, CardStatus status) {
        return cardRepository.findById(id)
                .map(card -> {
                    card.setStatus(status);
                    return CardDTO.fromEntity(cardRepository.save(card));
                });
    }

    public boolean deleteCard(String id) {
        if (cardRepository.existsById(id)) {
            cardRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private String generateCardNumber() {
        // Generate a 16-digit card number
        String cardNumber;
        do {
            cardNumber = String.format("%016d", Math.abs(UUID.randomUUID().getMostSignificantBits() % 10000000000000000L));
        } while (cardRepository.existsByCardNumber(cardNumber));
        return cardNumber;
    }

    public List<CardDetailDTO> getCardDetailsByOwnerId(String ownerId) {
        return cardRepository.findByOwnerId(ownerId)
                .stream()
                .map(CardEntity::getId)
                .map(this::getCardDetailById)
                .map(Optional::get)
                .toList();
    }
}
