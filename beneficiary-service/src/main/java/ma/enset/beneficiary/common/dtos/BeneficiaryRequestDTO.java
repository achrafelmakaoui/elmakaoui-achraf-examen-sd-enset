package ma.enset.beneficiary.common.dtos;

import ma.enset.beneficiary.common.enums.PersonType;

public record BeneficiaryRequestDTO(String nom, String prenom, String rib, PersonType type) {
}
