package mx.taller.cuentas.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import mx.taller.cuentas.service.impl.NumeroCuentaServiceImpl;

@SpringBootTest
class NumeroCuentaServiceContextTest {

        private final NumeroCuentaService numeroCuentaService;

        @Autowired
        NumeroCuentaServiceContextTest(NumeroCuentaService numeroCuentaService) {
                this.numeroCuentaService = numeroCuentaService;
        }

        @Test
        void springCreaElBeanDeNumeroCuentaService() {
                assertNotNull(numeroCuentaService);
                assertTrue(numeroCuentaService instanceof NumeroCuentaServiceImpl);
        }

        @Test
        void beanGeneraNumerosDeDiezDigitos() {
                assertTrue(numeroCuentaService.siguiente().matches("\\d{10}"));
        }
}