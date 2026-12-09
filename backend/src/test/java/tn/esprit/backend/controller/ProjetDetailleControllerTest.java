package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService projetDetailleService;

    @InjectMocks
    ProjetDetailleController controller;

    @Test
    void add_shouldMapDtoAndReturnSaved() {
        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class))).thenAnswer(i -> i.getArgument(0));

        ProjetDetaille result = controller.addProjetDetaille(
                new ProjetDetailleDTO(null, "Desc", "Java", 1500.0, LocalDate.of(2026, 12, 8)));

        assertEquals("Desc", result.getDescription());
        assertEquals("Java", result.getTechnologie());
        assertEquals(1500.0, result.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 8), result.getDateDebut());
    }

    @Test
    void update_shouldMapDtoAndReturnUpdated() {
        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class))).thenAnswer(i -> i.getArgument(0));

        ProjetDetaille result = controller.updateProjetDetaille(
                new ProjetDetailleDTO(1L, "Maj", "Spring", 2000.0, null));

        assertEquals(1L, result.getId());
        assertEquals("Spring", result.getTechnologie());
    }

    @Test
    void delete_shouldCallService() {
        controller.deleteProjetDetaille(1L);

        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void getById_shouldReturnProjetDetaille() {
        ProjetDetaille pd = new ProjetDetaille();
        pd.setId(1L);
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(pd);

        assertEquals(1L, controller.getProjetDetailleById(1L).getId());
    }

    @Test
    void getAll_shouldReturnList() {
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, controller.getAllProjetsDetailles().size());
    }

    @Test
    void getByProjet_shouldReturnList() {
        when(projetDetailleService.getProjetDetaillesByProjet(2L)).thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, controller.getProjetDetaillesByProjet(2L).size());
    }

    @Test
    void assignProjet_shouldReturnProjetDetaille() {
        ProjetDetaille pd = new ProjetDetaille();
        pd.setId(1L);
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 2L)).thenReturn(pd);

        assertEquals(1L, controller.assignProjetDetailleToProjet(1L, 2L).getId());
    }
}
