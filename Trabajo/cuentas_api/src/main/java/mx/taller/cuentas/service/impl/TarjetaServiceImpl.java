package mx.taller.cuentas.service.impl;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.exception.TarjetaNoEncontradaException;
import mx.taller.cuentas.model.Tarjeta;
import mx.taller.cuentas.repository.TarjetaRepository;
import mx.taller.cuentas.service.TarjetaService;
import mx.taller.cuentas.util.MontoUtil;

@Service
public class TarjetaServiceImpl implements TarjetaService {

    private final TarjetaRepository tarjetaRepository;

    public TarjetaServiceImpl(TarjetaRepository tarjetaRepository) {
        this.tarjetaRepository = tarjetaRepository;
    }

    @Override
    public Tarjeta crear(String numero, String tipo, BigDecimal limite) {
        MontoUtil.validarPositivo(limite);
        return tarjetaRepository.save(new Tarjeta(numero, tipo, limite));
    }

    @Override
    public Tarjeta buscarPorId(Long id) {
        return tarjetaRepository.findById(id)
                .orElseThrow(() -> new TarjetaNoEncontradaException(id));
    }
}