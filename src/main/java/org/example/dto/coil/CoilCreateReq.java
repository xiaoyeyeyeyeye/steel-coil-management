package org.example.dto.coil;

import lombok.Data;
import org.example.entity.SteelCoil;

@Data
public class CoilCreateReq {
    private String coilNo;
    private String coilName;
    private String coilGrade;
    private String coilSize;
    private SteelCoil.Status status;
    private Long locationId;
    private Long manufacturerId;
    private String remark;
}
