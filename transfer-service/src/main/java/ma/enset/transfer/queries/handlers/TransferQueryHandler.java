package ma.enset.transfer.queries.handlers;

import ma.enset.transfer.common.queries.GetAllTransfersQuery;
import ma.enset.transfer.common.queries.GetTransferByIdQuery;
import ma.enset.transfer.common.queries.GetTransfersByBeneficiaryQuery;
import ma.enset.transfer.queries.entities.Transfer;
import ma.enset.transfer.queries.repositories.TransferRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransferQueryHandler {
    private final TransferRepository repository;

    public TransferQueryHandler(TransferRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public List<Transfer> handle(GetAllTransfersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Transfer handle(GetTransferByIdQuery query) {
        return repository.findById(query.id()).orElseThrow(() -> new RuntimeException("Virement introuvable : " + query.id()));
    }

    @QueryHandler
    public List<Transfer> handle(GetTransfersByBeneficiaryQuery query) {
        return repository.findByBeneficiaryId(query.beneficiaryId());
    }
}
