package ma.enset.beneficiary;

import ma.enset.beneficiary.commands.aggregates.BeneficiaryAggregate;
import ma.enset.beneficiary.common.commands.CreateBeneficiaryCommand;
import ma.enset.beneficiary.common.commands.DeleteBeneficiaryCommand;
import ma.enset.beneficiary.common.commands.UpdateBeneficiaryCommand;
import ma.enset.beneficiary.common.enums.PersonType;
import ma.enset.beneficiary.common.events.BeneficiaryCreatedEvent;
import ma.enset.beneficiary.common.events.BeneficiaryDeletedEvent;
import ma.enset.beneficiary.common.events.BeneficiaryUpdatedEvent;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BeneficiaryAggregateTest {
    private static final String RIB = "123456789012345678901234";
    private AggregateTestFixture<BeneficiaryAggregate> fixture;

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(BeneficiaryAggregate.class);
    }

    @Test
    void createBeneficiaryWithValidRib() {
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand("b1", "Alami", "Ahmed", RIB, PersonType.PHYSIQUE))
                .expectSuccessfulHandlerExecution()
                .expectEvents(new BeneficiaryCreatedEvent("b1", "Alami", "Ahmed", RIB, PersonType.PHYSIQUE));
    }

    @Test
    void createBeneficiaryWithInvalidRib() {
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand("b1", "Alami", "Ahmed", "12AB", PersonType.PHYSIQUE))
                .expectException(IllegalArgumentException.class)
                .expectNoEvents();
    }

    @Test
    void createBeneficiaryWithoutName() {
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand("b1", "", "Ahmed", RIB, PersonType.PHYSIQUE))
                .expectException(IllegalArgumentException.class);
    }

    @Test
    void createMoralPersonWithoutPrenom() {
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand("b2", "OCP SA", null, RIB, PersonType.MORALE))
                .expectEvents(new BeneficiaryCreatedEvent("b2", "OCP SA", null, RIB, PersonType.MORALE));
    }

    @Test
    void updateBeneficiary() {
        fixture.given(new BeneficiaryCreatedEvent("b1", "Alami", "Ahmed", RIB, PersonType.PHYSIQUE))
                .when(new UpdateBeneficiaryCommand("b1", "Alami", "Omar", RIB, PersonType.PHYSIQUE))
                .expectEvents(new BeneficiaryUpdatedEvent("b1", "Alami", "Omar", RIB, PersonType.PHYSIQUE));
    }

    @Test
    void deleteBeneficiary() {
        fixture.given(new BeneficiaryCreatedEvent("b1", "Alami", "Ahmed", RIB, PersonType.PHYSIQUE))
                .when(new DeleteBeneficiaryCommand("b1"))
                .expectEvents(new BeneficiaryDeletedEvent("b1"))
                .expectMarkedDeleted();
    }
}
