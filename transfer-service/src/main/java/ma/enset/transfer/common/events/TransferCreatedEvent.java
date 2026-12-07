package ma.enset.transfer.common.events;

import ma.enset.transfer.common.enums.TransferStatus;
import ma.enset.transfer.common.enums.TransferType;

import java.util.Date;

public record TransferCreatedEvent(String id, String beneficiaryId, String sourceRib, double amount, String description, Date date, TransferType type, TransferStatus status) {
}
