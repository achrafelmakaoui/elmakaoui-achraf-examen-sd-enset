package ma.enset.beneficiary.queries.handlers;

import ma.enset.beneficiary.common.queries.GetAllBeneficiariesQuery;
import ma.enset.beneficiary.common.queries.GetBeneficiaryByIdQuery;
import ma.enset.beneficiary.queries.entities.Beneficiary;
import ma.enset.beneficiary.queries.repositories.BeneficiaryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BeneficiaryQueryHandler {
    private final BeneficiaryRepository repository;

    public BeneficiaryQueryHandler(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public List<Beneficiary> handle(GetAllBeneficiariesQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Beneficiary handle(GetBeneficiaryByIdQuery query) {
        return repository.findById(query.id()).orElseThrow(() -> new RuntimeException("Beneficiaire introuvable : " + query.id()));
    }
}
