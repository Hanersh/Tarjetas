package com.prueba.tarjetas.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prueba.tarjetas.model.*;
import com.prueba.tarjetas.entity.AuditLog;
import com.prueba.tarjetas.entity.Tarjeta;
import com.prueba.tarjetas.repository.TarjetaRepository;
import com.prueba.tarjetas.repository.AuditLogRepository;
import com.prueba.tarjetas.exception.NotFoundException;
import com.prueba.tarjetas.util.CardUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Objects;
import java.util.Optional;

@Service
public class TarjetaService {

    private static final Logger log = LoggerFactory.getLogger(TarjetaService.class);

    private final TarjetaRepository tarjetaRepo;
    private final AuditLogRepository auditRepo;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public TarjetaService(TarjetaRepository tarjetaRepo, AuditLogRepository auditRepo) {
        this.tarjetaRepo = tarjetaRepo;
        this.auditRepo = auditRepo;
    }

    //Crear tarjeta

    @Transactional
    public CardResponse crearTarjeta(CardCreateRequest req) {
        // Validaciones básicas (adicionales a @Valid)
        if (req == null) {
            return new CardResponse("99", "Request inválido", null, null, null);
        }

        String identifier = CardUtils.generateIdentifier(req.getPan(), java.time.LocalDate.now());
        int validation = CardUtils.randomValidationNumber();
        String panMasked = CardUtils.maskPan(req.getPan());

        Tarjeta t = new Tarjeta();
        t.setPan(req.getPan());
        t.setPanMasked(panMasked); // asegura que Tarjeta tenga este campo
        t.setTitular(req.getTitular());
        t.setCedula(req.getCedula());
        t.setTelefono(req.getTelefono());
        t.setTipo(req.getTipo());
        t.setEstado("CREADA");
        t.setIdentificador(identifier);
        t.setNumeroValidacion(validation);

        tarjetaRepo.save(t);

        // JSON seguro
        try {
            AuditLog a = new AuditLog();
            a.setEntity("TARJETA");
            a.setEntityId(identifier);
            a.setAction("CREATE");
            String payload = objectMapper.writeValueAsString(
                    new AuditPayload(panMasked, "CREADA")
            );
            a.setPayload(payload);
            a.setCreateAt(Instant.now());
            auditRepo.save(a);
        } catch (Exception ex) {
            log.warn("No se pudo guardar audit log (CREATE) para tarjeta {}: {}", identifier, ex.getMessage());
        }

        return new CardResponse("00", "Éxito", validation, panMasked, identifier);
    }

    //Enrolar tarjeta/(activar)
    @Transactional
    public CardResponse enrolarTarjeta(EnrollRequest req) {
        Optional<Tarjeta> opt = tarjetaRepo.findByIdentificador(req.getIdentifier());
        if (opt.isEmpty()) {
            return new CardResponse("01", "Tarjeta no existe", null, null, null);
        }

        Tarjeta t = opt.get();
        // usar Objects.equals para evitar NPE
        if (!Objects.equals(t.getNumeroValidacion(), req.getValidationNumber())) {
            return new CardResponse("02", "Número de validación inválido", null, t.getPanMasked(), t.getIdentificador());
        }

        t.setEstado("ENROLADA");
        tarjetaRepo.save(t);

        try {
            AuditLog a = new AuditLog();
            a.setEntity("TARJETA");
            a.setEntityId(t.getIdentificador());
            a.setAction("ENROLL");
            a.setPayload(objectMapper.writeValueAsString(new AuditPayload(null, "ENROLADA")));
            a.setCreateAt(Instant.now());
            auditRepo.save(a);
        } catch (Exception ex) {
            log.warn("No se pudo guardar audit log (ENROLL) para tarjeta {}: {}", t.getIdentificador(), ex.getMessage());
        }

        return new CardResponse("00", "Éxito", null, t.getPanMasked(), t.getIdentificador());
    }

    //Consultar una tarjeta con identificador
    @Transactional(readOnly = true)
    public CardInfoResponse consultarTarjeta(String identifier) {
        Tarjeta t = tarjetaRepo.findByIdentificador(identifier)
                .orElseThrow(() -> new NotFoundException("Tarjeta no existe"));
        return new CardInfoResponse(t.getPanMasked(), t.getTitular(), t.getCedula(), t.getTelefono(), t.getEstado());
    }

    //Eliminación de la lógica de la tarjeta
    @Transactional
    public GenericResponse eliminarTarjeta(String identifier) {
        Optional<Tarjeta> opt = tarjetaRepo.findByIdentificador(identifier);
        if (opt.isEmpty()) {
            return new GenericResponse("01", "No se ha eliminado la tarjeta");
        }
        Tarjeta t = opt.get();
        t.setEstado("INACTIVA");
        tarjetaRepo.save(t);

        try {
            AuditLog a = new AuditLog();
            a.setEntity("TARJETA");
            a.setEntityId(identifier);
            a.setAction("DELETE");
            a.setPayload(objectMapper.writeValueAsString(new AuditPayload(null, "INACTIVA")));
            a.setCreateAt(Instant.now());
            auditRepo.save(a);
        } catch (Exception ex) {
            log.warn("No se pudo guardar audit log (DELETE) para la tarjeta {}: {}", identifier, ex.getMessage());
        }

        return new GenericResponse("00", "Se ha eliminado la tarjeta");
    }

    // Clase interna simple para el payload auditoría
    private static class AuditPayload {
        public String panMasked;
        public String estado;
        public AuditPayload(String panMasked, String estado) {
            this.panMasked = panMasked;
            this.estado = estado;
        }
    }
}
