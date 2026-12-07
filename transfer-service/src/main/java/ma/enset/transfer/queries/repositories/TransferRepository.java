package ma.enset.transfer.queries.repositories;

import ma.enset.transfer.queries.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, String> {
    List<Transfer> findByBeneficiaryId(String beneficiaryId);
}
