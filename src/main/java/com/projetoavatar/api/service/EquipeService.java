package com.projetoavatar.api.service;

import com.projetoavatar.api.repository.EquipeRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

@Transactional
@Service
@AllArgsConstructor
public class EquipeService {

    private final EquipeRepository equipeRepository;

    
}
