package ma.enset.transfer.common.dtos;

import ma.enset.transfer.common.enums.TransferType;

public record TransferRequestDTO(String beneficiaryId, String sourceRib, double amount, String description, TransferType type) {
}
