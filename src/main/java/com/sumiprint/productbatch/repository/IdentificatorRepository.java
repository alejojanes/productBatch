package com.sumiprint.productbatch.repository;

import com.sumiprint.productbatch.model.Identificator;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdentificatorRepository extends CrudRepository<Identificator, Long> {

}
