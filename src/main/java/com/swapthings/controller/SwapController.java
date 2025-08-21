package com.swapthings.controller;

import com.swapthings.model.Swap;
import com.swapthings.service.SwapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/swaps")
public class SwapController {
    @Autowired
    private SwapService swapService;

    @PostMapping
    public ResponseEntity<Swap> createSwap(@RequestBody Swap swap) {
        Swap createdSwap = swapService.createSwap(swap);
        return ResponseEntity.ok(createdSwap);
    }
}