package ma.enset.transfer.common.dtos;

import ma.enset.transfer.common.enums.TransferStatus;

public record ChangeStatusRequestDTO(TransferStatus status) {
}
