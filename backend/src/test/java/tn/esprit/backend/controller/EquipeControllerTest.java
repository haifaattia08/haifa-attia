package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService equipeService;

    @InjectMocks
    EquipeController controller;

    @Test
    void add_withoutEntreprise_shouldMapDto() {
        when(equipeService.addEquipe(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        Equipe result = controller.addEquipe(new EquipeDTO(null, "Alpha", "Java", null));

        assertEquals("Alpha", result.getNom());
        assertNull(result.getEntreprise());
    }

    @Test
    void add_withEntreprise_shouldMapNestedDto() {
        when(equipeService.addEquipe(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        Equipe result = controller.addEquipe(new EquipeDTO(null, "Alpha", "Java",
                new EntrepriseDTO(2L, "Esprit", "Tunis")));

        assertEquals(2L, result.getEntreprise().getId());
        assertEquals("Esprit", result.getEntreprise().getNom());
    }

    @Test
    void update_shouldMapDtoAndReturnUpdated() {
        when(equipeService.updateEquipe(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        Equipe result = controller.updateEquipe(new EquipeDTO(1L, "Beta", "Angular", null));

        assertEquals(1L, result.getId());
        assertEquals("Beta", result.getNom());
    }

    @Test
    void delete_shouldCallService() {
        controller.deleteEquipe(1L);

        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void getById_shouldReturnEquipe() {
        Equipe e = new Equipe();
        e.setId(1L);
        when(equipeService.getEquipeById(1L)).thenReturn(e);

        assertEquals(1L, controller.getEquipeById(1L).getId());
    }

    @Test
    void getAll_shouldReturnList() {
        when(equipeService.getAllEquipes()).thenReturn(List.of(new Equipe()));

        assertEquals(1, controller.getAllEquipes().size());
    }

    @Test
    void getByEntreprise_shouldReturnList() {
        when(equipeService.getEquipesByEntreprise(2L)).thenReturn(List.of(new Equipe(), new Equipe()));

        assertEquals(2, controller.getEquipesByEntreprise(2L).size());
    }

    @Test
    void assignEntreprise_shouldReturnEquipe() {
        Equipe e = new Equipe();
        e.setId(1L);
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);

        assertEquals(1L, controller.assignEquipeToEntreprise(1L, 2L).getId());
    }

    @Test
    void assignProjet_shouldReturnEquipe() {
        Equipe e = new Equipe();
        e.setId(1L);
        when(equipeService.assignEquipeToProjet(1L, 3L)).thenReturn(e);

        assertEquals(1L, controller.assignEquipeToProjet(1L, 3L).getId());
    }
}
