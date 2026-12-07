package ma.enset.beneficiary.queries.handlers;

import ma.enset.beneficiary.common.events.BeneficiaryCreatedEvent;
import ma.enset.beneficiary.common.events.BeneficiaryDeletedEvent;
import ma.enset.beneficiary.common.events.BeneficiaryUpdatedEvent;
import ma.enset.beneficiary.queries.entities.Beneficiary;
import ma.enset.beneficiary.queries.repositories.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class BeneficiaryEventHandler {
    private final BeneficiaryRepository repository;

    public BeneficiaryEventHandler(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {
        repository.save(new Beneficiary(event.id(), event.nom(), event.prenom(), event.rib(), event.type()));
    }

    @EventHandler
    public void on(BeneficiaryUpdatedEvent event) {
        repository.save(new Beneficiary(event.id(), event.nom(), event.prenom(), event.rib(), event.type()));
    }

    @EventHandler
    public void on(BeneficiaryDeletedEvent event) {
        repository.deleteById(event.id());
    }
}
