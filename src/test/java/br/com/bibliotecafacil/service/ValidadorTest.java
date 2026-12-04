package br.com.bibliotecafacil.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.Year;

class ValidadorTest {
    @Test void rejectsBlankRequiredFields() {
        assertThrows(IllegalArgumentException.class, () -> Validador.obrigatorio("  ", "Título"));
    }
    @Test void acceptsTrimmedRequiredFields() {
        assertEquals("Dom Casmurro", Validador.obrigatorio(" Dom Casmurro ", "Título"));
    }
    @Test void validatesEmail() {
        assertDoesNotThrow(() -> Validador.email("aluno@example.com"));
        assertThrows(IllegalArgumentException.class, () -> Validador.email("email-invalido"));
    }
    @Test void validatesPublicationYear() {
        assertDoesNotThrow(() -> Validador.anoPublicacao(Year.now().getValue()));
        assertThrows(IllegalArgumentException.class, () -> Validador.anoPublicacao(Year.now().getValue()+1));
    }
}
