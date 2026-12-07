package ma.enset.transfer;

import ma.enset.transfer.commands.aggregates.TransferAggregate;
import ma.enset.transfer.common.commands.ChangeTransferStatusCommand;
import ma.enset.transfer.common.commands.CreateTransferCommand;
import ma.enset.transfer.common.enums.TransferStatus;
import ma.enset.transfer.common.enums.TransferType;
import ma.enset.transfer.common.events.TransferCreatedEvent;
import ma.enset.transfer.common.events.TransferStatusChangedEvent;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

class TransferAggregateTest {
    private static final String RIB = "123456789012345678901234";
    private final Date date = new Date();
    private AggregateTestFixture<TransferAggregate> fixture;

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(TransferAggregate.class);
    }

    private TransferCreatedEvent created() {
        return new TransferCreatedEvent("t1", "b1", RIB, 500, "loyer", date, TransferType.NORMAL, TransferStatus.PENDING);
    }

    @Test
    void createValidTransfer() {
        fixture.givenNoPriorActivity()
                .when(new CreateTransferCommand("t1", "b1", RIB, 500, "loyer", date, TransferType.NORMAL))
                .expectSuccessfulHandlerExecution()
                .expectEvents(created());
    }

    @Test
    void rejectAmountEqualTo100() {
        fixture.givenNoPriorActivity()
                .when(new CreateTransferCommand("t1", "b1", RIB, 100, "loyer", date, TransferType.NORMAL))
                .expectException(IllegalArgumentException.class)
                .expectNoEvents();
    }

    @Test
    void rejectInsufficientBalance() {
        fixture.givenNoPriorActivity()
                .when(new CreateTransferCommand("t1", "b1", RIB, 20000, "voiture", date, TransferType.INSTANTANE))
                .expectException(IllegalStateException.class)
                .expectNoEvents();
    }

    @Test
    void pendingToExecuted() {
        fixture.given(created())
                .when(new ChangeTransferStatusCommand("t1", TransferStatus.EXECUTED))
                .expectEvents(new TransferStatusChangedEvent("t1", TransferStatus.PENDING, TransferStatus.EXECUTED));
    }

    @Test
    void pendingToRejected() {
        fixture.given(created())
                .when(new ChangeTransferStatusCommand("t1", TransferStatus.REJECTED))
                .expectEvents(new TransferStatusChangedEvent("t1", TransferStatus.PENDING, TransferStatus.REJECTED));
    }

    @Test
    void pendingToCanceled() {
        fixture.given(created())
                .when(new ChangeTransferStatusCommand("t1", TransferStatus.CANCELED))
                .expectEvents(new TransferStatusChangedEvent("t1", TransferStatus.PENDING, TransferStatus.CANCELED));
    }

    @Test
    void executedToCanceledIsForbidden() {
        fixture.given(created(), new TransferStatusChangedEvent("t1", TransferStatus.PENDING, TransferStatus.EXECUTED))
                .when(new ChangeTransferStatusCommand("t1", TransferStatus.CANCELED))
                .expectException(IllegalStateException.class)
                .expectNoEvents();
    }

    @Test
    void rejectedToExecutedIsForbidden() {
        fixture.given(created(), new TransferStatusChangedEvent("t1", TransferStatus.PENDING, TransferStatus.REJECTED))
                .when(new ChangeTransferStatusCommand("t1", TransferStatus.EXECUTED))
                .expectException(IllegalStateException.class);
    }

    @Test
    void pendingToPendingIsForbidden() {
        fixture.given(created())
                .when(new ChangeTransferStatusCommand("t1", TransferStatus.PENDING))
                .expectException(IllegalStateException.class);
    }
}
