package dasturlash.uz.profile.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import dasturlash.uz.profile.dto.card.CardDetailDTO;
import dasturlash.uz.profile.dto.notification.NotificationDTO;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProfileDetailDTO {
    private String id;

    private String name;
    private String surname;
    private String phoneNumber;
    private List<CardDetailDTO> cardList;
    private List<NotificationDTO> notificationList;
}
