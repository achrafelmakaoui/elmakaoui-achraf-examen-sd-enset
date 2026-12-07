# Diagramme de classe global

```mermaid
classDiagram
    class Beneficiary {
        String id
        String nom
        String prenom
        String rib
        PersonType type
    }
    class PersonType {
        <<enumeration>>
        PHYSIQUE
        MORALE
    }
    class Transfer {
        String id
        String beneficiaryId
        String sourceRib
        double amount
        String description
        Date date
        TransferType type
        TransferStatus status
    }
    class TransferType {
        <<enumeration>>
        NORMAL
        INSTANTANE
    }
    class TransferStatus {
        <<enumeration>>
        PENDING
        EXECUTED
        REJECTED
        CANCELED
    }
    class BeneficiaryAggregate {
        String id
        String nom
        String prenom
        String rib
        PersonType type
        -isRibValid(rib) boolean
    }
    class TransferAggregate {
        String id
        double amount
        TransferStatus status
        -checkBalance(rib, amount) boolean
    }
    class CreateBeneficiaryCommand
    class UpdateBeneficiaryCommand
    class DeleteBeneficiaryCommand
    class BeneficiaryCreatedEvent
    class BeneficiaryUpdatedEvent
    class BeneficiaryDeletedEvent
    class CreateTransferCommand
    class ChangeTransferStatusCommand
    class TransferCreatedEvent
    class TransferStatusChangedEvent

    Beneficiary --> PersonType
    Transfer --> TransferType
    Transfer --> TransferStatus
    Beneficiary "1" -- "0..*" Transfer
    BeneficiaryAggregate ..> CreateBeneficiaryCommand
    BeneficiaryAggregate ..> UpdateBeneficiaryCommand
    BeneficiaryAggregate ..> DeleteBeneficiaryCommand
    BeneficiaryAggregate ..> BeneficiaryCreatedEvent
    BeneficiaryAggregate ..> BeneficiaryUpdatedEvent
    BeneficiaryAggregate ..> BeneficiaryDeletedEvent
    TransferAggregate ..> CreateTransferCommand
    TransferAggregate ..> ChangeTransferStatusCommand
    TransferAggregate ..> TransferCreatedEvent
    TransferAggregate ..> TransferStatusChangedEvent
```

## Transitions d'etat d'un virement

```mermaid
stateDiagram-v2
    [*] --> PENDING
    PENDING --> EXECUTED
    PENDING --> REJECTED
    PENDING --> CANCELED
    EXECUTED --> [*]
    REJECTED --> [*]
    CANCELED --> [*]
```
