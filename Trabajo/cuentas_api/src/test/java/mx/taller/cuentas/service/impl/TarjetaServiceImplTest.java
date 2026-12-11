package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.TarjetaNoEncontradaException;
import mx.taller.cuentas.model.Tarjeta;
import mx.taller.cuentas.repository.TarjetaRepository;

@ExtendWith(MockitoExtension.class)
class TarjetaServiceImplTest {

    @Mock
    private TarjetaRepository tarjetaRepository;

    @InjectMocks
    private TarjetaServiceImpl tarjetaService;

    @Test
    void crearGuardaLaTarjetaConLimitePositivo() {
        when(tarjetaRepository.save(any(Tarjeta.class))).thenAnswer(invocacion -> {
            Tarjeta tarjeta = invocacion.getArgument(0);
            tarjeta.setId(1L);
            return tarjeta;
        });

        Tarjeta creada = tarjetaService.crear("4000123412341234", "CREDITO", new BigDecimal("2500.00"));

        assertAll(
                () -> assertEquals(1L, creada.getId()),
                () -> assertEquals("4000123412341234", creada.getNumero()),
                () -> assertEquals("CREDITO", creada.getTipo()),
                () -> assertEquals(new BigDecimal("2500.00"), creada.getLimite()));
        verify(tarjetaRepository).save(any(Tarjeta.class));
    }

    @Test
    void crearConLimiteCeroLanzaDatoInvalidoYNoGuarda() {
        assertThrows(DatoInvalidoException.class,
                () -> tarjetaService.crear("4000123412341234", "CREDITO", BigDecimal.ZERO));

        verify(tarjetaRepository, never()).save(any(Tarjeta.class));
    }

    @Test
    void buscarPorIdDevuelveLaTarjetaExistente() {
        Tarjeta tarjeta = new Tarjeta("4000123412341234", "CREDITO", new BigDecimal("2500.00"));
        tarjeta.setId(1L);
        when(tarjetaRepository.findById(1L)).thenReturn(Optional.of(tarjeta));

        assertSame(tarjeta, tarjetaService.buscarPorId(1L));
    }

    @Test
    void buscarPorIdInexistenteLanzaTarjetaNoEncontrada() {
        when(tarjetaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(TarjetaNoEncontradaException.class, () -> tarjetaService.buscarPorId(99L));
    }
}