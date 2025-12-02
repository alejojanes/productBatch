package com.sumiprint.productbatch.processor;

import com.google.gson.Gson;
import com.sumiprint.productbatch.model.ControlProcess;
import com.sumiprint.productbatch.model.Identificator;
import com.sumiprint.productbatch.model.ResponseProduct;
import com.sumiprint.productbatch.model.sofsin.Product;
import com.sumiprint.productbatch.usecase.IdentificatorService;
import com.sumiprint.productbatch.usecase.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.Objects;

public class ProductProcessor implements ItemProcessor<Product, com.sumiprint.productbatch.model.ControlProcess>{

	private static final Logger log = LoggerFactory.getLogger(ProductProcessor.class);
	private static final String PROCESS = "PRODUCTS";


	@Autowired
	private ProductService productService;
	@Autowired
	private IdentificatorService identificatorService;

	
	@Override
	public ControlProcess process(Product item) throws Exception {

		log.info("Integrando producto {}",item);
		String res = productService.sendProductToHubspot(item);

		Gson gson = new Gson();
		ResponseProduct response = gson.fromJson(res, ResponseProduct.class);

		if(Objects.nonNull(response)) {
			Identificator identificator = new Identificator();
			identificator.setId(response.getProperties().getHs_sku());
			identificator.setIdHubspot(response.getId());
			identificator.setProcess(PROCESS);
			identificatorService.save(identificator);
		}

		log.info("Resultado integracion {}",res);
		ControlProcess controlProcessCursor = new ControlProcess();
		controlProcessCursor.setProcess(PROCESS);
		controlProcessCursor.setLastId(item.getFechacreacion());
		controlProcessCursor.setLastDate(LocalDateTime.now());

		return controlProcessCursor;
	}

}
