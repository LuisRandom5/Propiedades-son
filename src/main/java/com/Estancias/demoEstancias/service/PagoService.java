package com.Estancias.demoEstancias.service;

import com.Estancias.demoEstancias.model.Pago;
import com.Estancias.demoEstancias.repository.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PagoService {

    private final PagoRepository pagoRepository;

    @Autowired
    public PagoService(PagoRepository pagoRepository) {
        this.pagoRepository = pagoRepository;
    }

    public List<Pago> getAllPagos() {
        return pagoRepository.findAll();
    }

    public Optional<Pago> getPagoById(Integer id) {
        return pagoRepository.findById(id);
    }

    public Pago savePago(Pago pago) {
        // Lógica de negocio: procesar el pago con una pasarela, actualizar estado de reservación, etc.
        return pagoRepository.save(pago);
    }

    public void deletePago(Integer id) {
        pagoRepository.deleteById(id);
    }

    public Pago updatePago(Integer id, Pago pagoDetails) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado con id: " + id));

        pago.setMonto(pagoDetails.getMonto());
        pago.setMetodoPago(pagoDetails.getMetodoPago());
        pago.setEstadoPago(pagoDetails.getEstadoPago());
        pago.setFechaPago(pagoDetails.getFechaPago());
        pago.setReferenciaTransaccion(pagoDetails.getReferenciaTransaccion());
        pago.setNotas(pagoDetails.getNotas());

        return pagoRepository.save(pago);
    }
}
