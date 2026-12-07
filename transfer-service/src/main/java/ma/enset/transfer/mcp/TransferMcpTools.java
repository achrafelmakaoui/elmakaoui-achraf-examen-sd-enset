package ma.enset.transfer.mcp;

import ma.enset.transfer.common.enums.TransferStatus;
import ma.enset.transfer.queries.entities.Transfer;
import ma.enset.transfer.queries.repositories.TransferRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransferMcpTools {
    private final TransferRepository repository;

    public TransferMcpTools(TransferRepository repository) {
        this.repository = repository;
    }

    @Tool(description = "Retourne la liste de tous les virements")
    public List<Transfer> getAllTransfers() {
        return repository.findAll();
    }

    @Tool(description = "Retourne un virement par son identifiant")
    public Transfer getTransferById(@ToolParam(description = "identifiant du virement") String id) {
        return repository.findById(id).orElse(null);
    }

    @Tool(description = "Retourne les virements d'un beneficiaire")
    public List<Transfer> getTransfersByBeneficiary(@ToolParam(description = "identifiant du beneficiaire") String beneficiaryId) {
        return repository.findByBeneficiaryId(beneficiaryId);
    }

    @Tool(description = "Retourne les virements ayant un etat donne : PENDING, EXECUTED, REJECTED ou CANCELED")
    public List<Transfer> getTransfersByStatus(@ToolParam(description = "etat du virement") TransferStatus status) {
        return repository.findAll().stream().filter(t -> t.getStatus() == status).toList();
    }
}
