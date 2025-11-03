package com.sematec.mapstruct.service;

import com.sematec.mapstruct.dto.CommerceDto;
import com.sematec.mapstruct.mapper.CommerceMapper;
import com.sematec.mapstruct.model.Commerce;
import com.sematec.mapstruct.repository.CommerceRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class CommerceService {

    @Autowired
    CommerceRepository repository;

    @Autowired
    CommerceMapper mapper;

    public void save( CommerceDto commerceDTO) {
        log.info("Saving new product");
        Commerce c=mapper.dtoToModel(commerceDTO);
        repository.save(c);
    }

    public List<Commerce> findAll() {
        log.info("Fetching all products");
        return repository.findAll();
    }

    public Commerce findOne(int id) {
        log.info("Searching product id {} ", id);
        return repository.findById(id).orElse(null);
    }
}
