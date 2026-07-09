package com.thgcastro.notificacao.business.dto;

import com.thgcastro.notificacao.business.dto.enums.StatusNotificacaoEnum;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StatusTarefaDTO {

    private String id;
    private StatusNotificacaoEnum statusNotificacaoEnum;
}
