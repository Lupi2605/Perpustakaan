package com.luthfi.peminjaman.cqrs.handlers;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luthfi.peminjaman.cqrs.commands.DeletePeminjamanCommand;
import com.luthfi.peminjaman.cqrs.dispatcher.CommandDispatcher;
import com.luthfi.peminjaman.cqrs.dispatcher.CommandHandler;
import com.luthfi.peminjaman.repository.PeminjamanRepository;

@Service
public class DeletePeminjamanHandler implements CommandHandler<DeletePeminjamanCommand, Void> {

    @Autowired
    private PeminjamanRepository peminjamanRepository;

    @Autowired
    private CommandDispatcher commandDispatcher;

    @PostConstruct
    public void register() {
        commandDispatcher.registerHandler(DeletePeminjamanCommand.class, this);
    }

    @Override
    public Void handle(DeletePeminjamanCommand command) {
        peminjamanRepository.deleteById(command.getId());
        return null;
    }
}
