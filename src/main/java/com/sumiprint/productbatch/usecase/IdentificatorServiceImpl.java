package com.sumiprint.productbatch.usecase;

import com.sumiprint.productbatch.model.Identificator;
import com.sumiprint.productbatch.repository.IdentificatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class IdentificatorServiceImpl implements IdentificatorService {

    @Autowired
    private IdentificatorRepository identificatorRepository;

    @Override
    public Identificator save(Identificator identificator) {
        return identificatorRepository.save(identificator);
    }

}
