package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NumeroCuentaServiceImplTest {

        private NumeroCuentaServiceImpl service;

        @BeforeEach
        void setUp() {
                service = new NumeroCuentaServiceImpl();
        }

        @Test
        void siguienteDevuelveDiezDigitos() {
                assertTrue(service.siguiente().matches("\\d{10}"));
        }

        @Test
        void siguienteDevuelveNumerosConsecutivos() {
                long primero = Long.parseLong(service.siguiente());
                long segundo = Long.parseLong(service.siguiente());

                assertEquals(primero + 1, segundo);
        }
}