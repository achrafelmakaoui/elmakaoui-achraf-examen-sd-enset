package ma.enset.transfer.queries.handlers;

import ma.enset.transfer.common.events.TransferCreatedEvent;
import ma.enset.transfer.common.events.TransferStatusChangedEvent;
import ma.enset.transfer.queries.entities.Transfer;
import ma.enset.transfer.queries.repositories.TransferRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class TransferEventHandler {
    private final TransferRepository repository;

    public TransferEventHandler(TransferRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(TransferCreatedEvent event) {
        repository.save(new Transfer(event.id(), event.beneficiaryId(), event.sourceRib(), event.amount(),
                event.description(), event.date(), event.type(), event.status()));
    }

    @EventHandler
    public void on(TransferStatusChangedEvent event) {
        Transfer transfer = repository.findById(event.id()).orElseThrow();
        transfer.setStatus(event.newStatus());
        repository.save(transfer);
    }
}
