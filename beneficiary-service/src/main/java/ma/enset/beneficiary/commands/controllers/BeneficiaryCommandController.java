package ma.enset.beneficiary.commands.controllers;

import ma.enset.beneficiary.common.commands.CreateBeneficiaryCommand;
import ma.enset.beneficiary.common.commands.DeleteBeneficiaryCommand;
import ma.enset.beneficiary.common.commands.UpdateBeneficiaryCommand;
import ma.enset.beneficiary.common.dtos.BeneficiaryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/beneficiaries")
public class BeneficiaryCommandController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public BeneficiaryCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping
    public CompletableFuture<String> create(@RequestBody BeneficiaryRequestDTO request) {
        return commandGateway.send(new CreateBeneficiaryCommand(UUID.randomUUID().toString(), request.nom(), request.prenom(), request.rib(), request.type()));
    }

    @PutMapping("/{id}")
    public CompletableFuture<Object> update(@PathVariable String id, @RequestBody BeneficiaryRequestDTO request) {
        return commandGateway.send(new UpdateBeneficiaryCommand(id, request.nom(), request.prenom(), request.rib(), request.type()));
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<Object> delete(@PathVariable String id) {
        return commandGateway.send(new DeleteBeneficiaryCommand(id));
    }

    @GetMapping("/events/{id}")
    public List<Object> events(@PathVariable String id) {
        return eventStore.readEvents(id).asStream().map(event -> (Object) event.getPayload()).toList();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception exception) {
        Throwable cause = exception;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        return ResponseEntity.badRequest().body(cause.getMessage());
    }
}
