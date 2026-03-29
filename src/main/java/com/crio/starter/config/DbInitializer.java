package com.crio.starter.config;

import javax.annotation.PostConstruct;
import com.crio.starter.repository.MemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DbInitializer {
    @Autowired
    private MemeRepository mRepository;
    
    @PostConstruct
    public void init() {
        mRepository.deleteAll();
    }
}
