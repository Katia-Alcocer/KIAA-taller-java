package mx.taller.cuentas.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.model.Cuenta;

@DataJpaTest
class CuentaRepositoryTest {

    private final CuentaRepository cuentaRepository;
    private final TestEntityManager entityManager;

    @Autowired
    CuentaRepositoryTest(CuentaRepository cuentaRepository, TestEntityManager entityManager) {
        this.cuentaRepository = cuentaRepository;
        this.entityManager = entityManager;
    }

    @Test
    void guardarAsignaId() {
        Cuenta cuenta = nuevaCuenta("100000001");

        Cuenta guardada = cuentaRepository.save(cuenta);

        assertNotNull(guardada.getId());
    }

    @Test
    void buscarPorIdLeeLaCuentaDeLaBaseDeDatos() {
        Cuenta guardada = cuentaRepository.save(nuevaCuenta("100000002"));
        Long id = guardada.getId();
        entityManager.flush();
        entityManager.clear();

        Cuenta encontrada = cuentaRepository.findById(id).orElseThrow();

        assertEquals("100000002", encontrada.getNumero());
        assertEquals("Ana López", encontrada.getTitular());
        assertEquals(new BigDecimal("125.50"), encontrada.getSaldo());
        assertEquals(EstatusCuenta.ACTIVA, encontrada.getEstatus());
    }

    @Test
    void buscarPorNumeroEncuentraExistentesYDevuelveVacioSiNoExiste() {
        cuentaRepository.save(nuevaCuenta("100000003"));
        entityManager.flush();
        entityManager.clear();

        assertTrue(cuentaRepository.findByNumero("100000003").isPresent());
        assertFalse(cuentaRepository.findByNumero("999999999").isPresent());
    }

    @Test
    void eliminarRemueveLaCuentaDeLaBaseDeDatos() {
        Cuenta guardada = cuentaRepository.save(nuevaCuenta("100000004"));
        Long id = guardada.getId();
        entityManager.flush();

        cuentaRepository.deleteById(id);
        entityManager.flush();
        entityManager.clear();

        assertFalse(cuentaRepository.findById(id).isPresent());
    }

    private Cuenta nuevaCuenta(String numero) {
        return new Cuenta(numero, "Ana López", new BigDecimal("125.50"));
    }
}