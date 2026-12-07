package ma.enset.transfer.common.commands;

import ma.enset.transfer.common.enums.TransferStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record ChangeTransferStatusCommand(@TargetAggregateIdentifier String id, TransferStatus status) {
}
