package org.example.controller;

import org.example.dto.ApiResponse;
import org.example.dto.coil.CoilCreateReq;
import org.example.dto.coil.CoilMoveReq;
import org.example.entity.SteelCoil;
import org.example.service.SteelCoilService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/steel-coils")
@RequiredArgsConstructor
public class SteelCoilController {
    private final SteelCoilService coilService;

    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }


    @PostMapping
    public ApiResponse<SteelCoil> create(@RequestBody CoilCreateReq req){
        return ApiResponse.ok(coilService.create(req));
    }

    @PostMapping("/move")
    public ApiResponse<Void> move(@RequestBody CoilMoveReq req){
        // coilService.move(req);
        return ApiResponse.ok(null);
    }

    @PostMapping("/{coilNo}/out")
    public ApiResponse<Void> out(@PathVariable String coilNo,
                                 @RequestParam Long operatorUserId,
                                 @RequestParam(required = false) String remarks){
        // coilService.out(coilNo, operatorUserId, remarks);
        return ApiResponse.ok(null);
    }
}