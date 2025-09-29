package app.service;

import app.model.Misterio;
import app.model.Pista;
import app.model.dto.AvaliacaoResponseDto;
import app.repository.MisterioRepository;
import app.repository.PistaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class MisterioServiceTest {

    @Mock
    private MisterioRepository misterioRepository;

    @Mock
    private PistaRepository pistaRepository;

    @InjectMocks
    private MisterioService misterioService;

    @Test
    void validarResposta_QuandoRespostaEstaCorreta_DeveRetornarSucesso() {
        // 1. ARRANJO (Arrange): Preparamos o cenário do teste.
        Misterio misterioMock = new Misterio();
        misterioMock.setId(1L);
        misterioMock.setSolucao("LEÃO");

        // Ensinamos o repositório FALSO a se comportar como queremos
        when(misterioRepository.buscaMisterio(1L)).thenReturn(Optional.of(misterioMock));

        // 2. AÇÃO (Act): AQUI ESTÁ A "CHAMADA" QUE VOCÊ PERGUNTOU!
        AvaliacaoResponseDto resultado = misterioService.validarResposta(1L, "leão");

        // 3. ASSERÇÃO (Assert): Verificamos se o resultado da chamada foi o esperado.
        assertNotNull(resultado);
        assertEquals("sucesso", resultado.status());
        assertTrue(resultado.isResolvido());
        assertNull(resultado.proximaPista());
    }

    @Test
    void validarResposta_QuandoRespostaEstaIncorreta_DeveRetornarErroComPista() {
        // 1. ARRANJO (Arrange)
        Misterio misterioMock = new Misterio();
        misterioMock.setId(1L);
        misterioMock.setSolucao("LEÃO");

        Pista pistaMock = new Pista(101L, "É o rei da selva.", "TEXTO", 1L);

        // Ensinamos os mocks
        when(misterioRepository.buscaMisterio(1L)).thenReturn(Optional.of(misterioMock));
        when(pistaRepository.retornaPistasVinculadasMisterio(1L)).thenReturn(Collections.singletonList(pistaMock));

        // 2. AÇÃO (Act): CHAMAMOS O MÉTODO NOVAMENTE, COM DADOS DIFERENTES
        AvaliacaoResponseDto resultado = misterioService.validarResposta(1L, "gato");

        // 3. ASSERÇÃO (Assert)
        assertNotNull(resultado);
        assertEquals("erro", resultado.status());
        assertFalse(resultado.isResolvido());
        assertNotNull(resultado.proximaPista());
        assertEquals(101L, resultado.proximaPista().id());
        assertEquals("É o rei da selva.", resultado.proximaPista().conteudo());
    }
}