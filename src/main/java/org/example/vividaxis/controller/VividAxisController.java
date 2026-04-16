package org.example.vividaxis.controller;

import org.example.vividaxis.dto.VividAxisResponse;
import org.example.vividaxis.dto.ItemDropRequest;
import org.example.vividaxis.service.VividAxisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cauldron")
@CrossOrigin(origins = "*")
public class VividAxisController {

    private final VividAxisService cauldronService;

    public VividAxisController(VividAxisService cauldronService) {
        this.cauldronService = cauldronService;
    }

    @PostMapping("/mix")
    public ResponseEntity<VividAxisResponse> mixItem(@RequestBody ItemDropRequest request) {
        String newColorHex = cauldronService.mixColor(request.getColor());
        return ResponseEntity.ok(new VividAxisResponse(newColorHex));
    }
}