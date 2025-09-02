package org.example.service;

import org.example.dto.coil.CoilCreateReq;
import org.example.dto.coil.CoilMoveReq;
import org.example.entity.*;
import org.example.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SteelCoilService {
    private final SteelCoilRepository coilRepo;
    private final LocationRepository locationRepo;
    private final ManufacturerRepository manufacturerRepo;

    @Transactional
    public SteelCoil create(CoilCreateReq req){
        if (coilRepo.existsByCoilNo(req.getCoilNo())) throw new IllegalArgumentException("coilNo exists");

        SteelCoil coil = SteelCoil.builder()
                .coilNo(req.getCoilNo())
                .coilName(req.getCoilName())
                .coilGrade(req.getCoilGrade())
                .coilSize(req.getCoilSize())
                .status(req.getStatus() == null ? SteelCoil.Status.在库 : req.getStatus())
                .remark(req.getRemark())
                .build();
        return coilRepo.save(coil);
    }
}
