package ma.enset.beneficiary.commands.aggregates;

import ma.enset.beneficiary.common.commands.CreateBeneficiaryCommand;
import ma.enset.beneficiary.common.commands.DeleteBeneficiaryCommand;
import ma.enset.beneficiary.common.commands.UpdateBeneficiaryCommand;
import ma.enset.beneficiary.common.enums.PersonType;
import ma.enset.beneficiary.common.events.BeneficiaryCreatedEvent;
import ma.enset.beneficiary.common.events.BeneficiaryDeletedEvent;
import ma.enset.beneficiary.common.events.BeneficiaryUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaryAggregate {
    @AggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private PersonType type;

    public BeneficiaryAggregate() {
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {
        validate(command.nom(), command.prenom(), command.rib(), command.type());
        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(command.id(), command.nom(), command.prenom(), command.rib(), command.type()));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.id = event.id();
        this.nom = event.nom();
        this.prenom = event.prenom();
        this.rib = event.rib();
        this.type = event.type();
    }

    @CommandHandler
    public void handle(UpdateBeneficiaryCommand command) {
        validate(command.nom(), command.prenom(), command.rib(), command.type());
        AggregateLifecycle.apply(new BeneficiaryUpdatedEvent(command.id(), command.nom(), command.prenom(), command.rib(), command.type()));
    }

    @EventSourcingHandler
    public void on(BeneficiaryUpdatedEvent event) {
        this.nom = event.nom();
        this.prenom = event.prenom();
        this.rib = event.rib();
        this.type = event.type();
    }

    @CommandHandler
    public void handle(DeleteBeneficiaryCommand command) {
        AggregateLifecycle.apply(new BeneficiaryDeletedEvent(command.id()));
    }

    @EventSourcingHandler
    public void on(BeneficiaryDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }

    private void validate(String nom, String prenom, String rib, PersonType type) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }
        if (type == null) {
            throw new IllegalArgumentException("Le type de personne est obligatoire");
        }
        if (type == PersonType.PHYSIQUE && (prenom == null || prenom.isBlank())) {
            throw new IllegalArgumentException("Le prenom est obligatoire pour une personne physique");
        }
        if (!isRibValid(rib)) {
            throw new IllegalArgumentException("RIB invalide : " + rib);
        }
    }

    private boolean isRibValid(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }
}
