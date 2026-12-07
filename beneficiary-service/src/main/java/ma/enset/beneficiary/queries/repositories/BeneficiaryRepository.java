package ma.enset.beneficiary.queries.repositories;

import ma.enset.beneficiary.queries.entities.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, String> {
}
