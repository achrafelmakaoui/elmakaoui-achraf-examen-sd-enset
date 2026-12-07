package ma.enset.transfer.commands.aggregates;

import ma.enset.transfer.common.commands.ChangeTransferStatusCommand;
import ma.enset.transfer.common.commands.CreateTransferCommand;
import ma.enset.transfer.common.enums.TransferStatus;
import ma.enset.transfer.common.enums.TransferType;
import ma.enset.transfer.common.events.TransferCreatedEvent;
import ma.enset.transfer.common.events.TransferStatusChangedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.Date;
import java.util.Map;
import java.util.Set;

@Aggregate
public class TransferAggregate {
    private static final Map<TransferStatus, Set<TransferStatus>> TRANSITIONS = Map.of(
            TransferStatus.PENDING, Set.of(TransferStatus.EXECUTED, TransferStatus.REJECTED, TransferStatus.CANCELED),
            TransferStatus.EXECUTED, Set.of(),
            TransferStatus.REJECTED, Set.of(),
            TransferStatus.CANCELED, Set.of()
    );

    @AggregateIdentifier
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private double amount;
    private String description;
    private Date date;
    private TransferType type;
    private TransferStatus status;

    public TransferAggregate() {
    }

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {
        if (command.beneficiaryId() == null || command.beneficiaryId().isBlank()) {
            throw new IllegalArgumentException("Le beneficiaire est obligatoire");
        }
        if (command.amount() <= 100) {
            throw new IllegalArgumentException("Le montant doit etre strictement superieur a 100 DH");
        }
        if (!checkBalance(command.sourceRib(), command.amount())) {
            throw new IllegalStateException("Solde insuffisant pour le compte " + command.sourceRib());
        }
        AggregateLifecycle.apply(new TransferCreatedEvent(command.id(), command.beneficiaryId(), command.sourceRib(),
                command.amount(), command.description(), command.date(), command.type(), TransferStatus.PENDING));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.id();
        this.beneficiaryId = event.beneficiaryId();
        this.sourceRib = event.sourceRib();
        this.amount = event.amount();
        this.description = event.description();
        this.date = event.date();
        this.type = event.type();
        this.status = event.status();
    }

    @CommandHandler
    public void handle(ChangeTransferStatusCommand command) {
        if (!TRANSITIONS.get(status).contains(command.status())) {
            throw new IllegalStateException("Transition non autorisee : " + status + " -> " + command.status());
        }
        AggregateLifecycle.apply(new TransferStatusChangedEvent(id, status, command.status()));
    }

    @EventSourcingHandler
    public void on(TransferStatusChangedEvent event) {
        this.status = event.newStatus();
    }

    private boolean checkBalance(String sourceRib, double amount) {
        double balance = 10000;
        return amount <= balance;
    }
}
