package ma.enset.beneficiary.mcp;

import ma.enset.beneficiary.queries.entities.Beneficiary;
import ma.enset.beneficiary.queries.repositories.BeneficiaryRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BeneficiaryMcpTools {
    private final BeneficiaryRepository repository;

    public BeneficiaryMcpTools(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @Tool(description = "Retourne la liste de tous les beneficiaires")
    public List<Beneficiary> getAllBeneficiaries() {
        return repository.findAll();
    }

    @Tool(description = "Retourne un beneficiaire par son identifiant")
    public Beneficiary getBeneficiaryById(@ToolParam(description = "identifiant du beneficiaire") String id) {
        return repository.findById(id).orElse(null);
    }
}
