package com.luthfi.peminjaman.cqrs.handlers;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luthfi.peminjaman.cqrs.dispatcher.QueryDispatcher;
import com.luthfi.peminjaman.cqrs.dispatcher.QueryHandler;
import com.luthfi.peminjaman.cqrs.queries.GetPeminjamanByIdQuery;
import com.luthfi.peminjaman.model.Peminjaman;
import com.luthfi.peminjaman.repository.PeminjamanRepository;

@Service
public class GetPeminjamanByIdHandler implements QueryHandler<GetPeminjamanByIdQuery, Peminjaman> {

    @Autowired
    private PeminjamanRepository peminjamanRepository;

    @Autowired
    private QueryDispatcher queryDispatcher;

    @PostConstruct
    public void register() {
        queryDispatcher.registerHandler(GetPeminjamanByIdQuery.class, this);
    }

    @Override
    public Peminjaman handle(GetPeminjamanByIdQuery query) {
        return peminjamanRepository.findById(query.getId()).orElse(null);
    }
}
