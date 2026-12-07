package ma.enset.transfer.common.commands;

import ma.enset.transfer.common.enums.TransferType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.Date;

public record CreateTransferCommand(@TargetAggregateIdentifier String id, String beneficiaryId, String sourceRib, double amount, String description, Date date, TransferType type) {
}
