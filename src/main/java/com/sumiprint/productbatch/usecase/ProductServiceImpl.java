package com.sumiprint.productbatch.usecase;

import com.sumiprint.productbatch.model.TraceLog;
import com.sumiprint.productbatch.model.hubspot.Item;
import com.sumiprint.productbatch.model.hubspot.Data;
import com.sumiprint.productbatch.model.mapper.ProductMapper;
import com.sumiprint.productbatch.model.sofsin.Product;
import com.sumiprint.productbatch.repository.TraceLogRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;


@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    @Value("${hubspot.service.url}")
    private String urlHubspot;

    @Value("${hubspot.access.token}")
    private String accesToken;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private TraceLogRepository traceLogRepository;

    private final ProductMapper contactMapper;

    public ProductServiceImpl(ProductMapper contactMapper) {
        this.contactMapper = contactMapper;
    }

    @Override
    public String sendProductToHubspot(Product tercero) {
        log.info("Transformando Product a item");
        Data data = transform(tercero);

        // Crear las cabeceras HTTP
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        headers.set("Authorization", "Bearer "+accesToken);

        // Crear el objeto HttpEntity para incluir las cabeceras y el cuerpo
        HttpEntity<Data> entity = new HttpEntity<>(data, headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(urlHubspot, HttpMethod.POST, entity, String.class);
            return response.getBody();
        }catch (HttpClientErrorException h){
            log.info("{}",h.getMessage());
            traceLogRepository.save(saveTrace("product",data,h.getMessage()));
        }
        return null;
    }

    private Data transform(Product product){
        Item item = contactMapper.fromTercero(product);
        Data data = new Data();
        data.setProperties(item);
        return data;
    }

    private TraceLog saveTrace(String process, Data request, String response){
        TraceLog traceLog = new TraceLog();
        traceLog.setProcess(process);
        traceLog.setRequest(request.toString());
        traceLog.setResponse(response);
        traceLog.setDaterecord(LocalDateTime.now());
        return traceLog;
    }

}
