package ch.dboeckli.springframeworkguru.kbe.order.services.services.beer;

import ch.guru.springframework.kbe.lib.dto.BeerDto;
import ch.guru.springframework.kbe.lib.dto.BeerPagedList;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Optional;
import java.util.UUID;

@Service
public class BeerServiceImpl implements BeerService {

    private final RestClient restClient;

    private final String beerServiceHost;

    private final String listBeerPath;

    private final String beerPath;

    private final String beerUpcPath;

    public BeerServiceImpl(RestClient.Builder restClientBuilder,
            @Value("${sfg.brewery.beer-service-host}") String beerServiceHost,
            @Value("${sfg.brewery.beer-service.list-path}") String listBeerPath,
            @Value("${sfg.brewery.beer-service.by-id-path}") String beerPath,
            @Value("${sfg.brewery.beer-service.by-upc-path}") String beerUpcPath) {
        this.restClient = restClientBuilder.build();
        this.beerServiceHost = beerServiceHost;
        this.listBeerPath = listBeerPath;
        this.beerPath = beerPath;
        this.beerUpcPath = beerUpcPath;
    }

    @Override
    public Optional<BeerDto> getBeerById(UUID uuid) {
        return Optional.ofNullable(
                restClient.get().uri(beerServiceHost + beerPath + uuid.toString()).retrieve().body(BeerDto.class));
    }

    @Override
    public Optional<BeerDto> getBeerByUpc(String upc) {
        return Optional
            .ofNullable(restClient.get().uri(beerServiceHost + beerUpcPath + upc).retrieve().body(BeerDto.class));
    }

    @Override
    public Optional<BeerPagedList> getListofBeers() {
        return Optional
            .ofNullable(restClient.get().uri(beerServiceHost + listBeerPath).retrieve().body(BeerPagedList.class));
    }

}
