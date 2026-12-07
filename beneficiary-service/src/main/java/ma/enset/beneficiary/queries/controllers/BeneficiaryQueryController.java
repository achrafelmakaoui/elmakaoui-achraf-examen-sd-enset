package ma.enset.beneficiary.queries.controllers;

import ma.enset.beneficiary.common.queries.GetAllBeneficiariesQuery;
import ma.enset.beneficiary.common.queries.GetBeneficiaryByIdQuery;
import ma.enset.beneficiary.queries.entities.Beneficiary;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/beneficiaries")
public class BeneficiaryQueryController {
    private final QueryGateway queryGateway;

    public BeneficiaryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<Beneficiary>> all() {
        return queryGateway.query(new GetAllBeneficiariesQuery(), ResponseTypes.multipleInstancesOf(Beneficiary.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<Beneficiary> byId(@PathVariable String id) {
        return queryGateway.query(new GetBeneficiaryByIdQuery(id), ResponseTypes.instanceOf(Beneficiary.class));
    }
}
