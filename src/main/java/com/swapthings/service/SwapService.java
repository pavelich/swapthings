package com.swapthings.service;

import com.swapthings.model.Swap;
import com.swapthings.repository.SwapRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SwapService {
    @Autowired
    private SwapRepository swapRepository;

    public Swap createSwap(Swap swap) {
        return swapRepository.save(swap);
    }
}