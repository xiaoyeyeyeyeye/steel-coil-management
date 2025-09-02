package org.example.dto.coil;

import lombok.Data;
import org.example.entity.SteelCoil;

@Data
public class CoilMoveReq {
    private String coilNo;
    private Long newLocationId;
    private Long operatorUserId;
    private SteelCoil.Status updateSource; // 可以定义为枚举，如果想记录来源
}
