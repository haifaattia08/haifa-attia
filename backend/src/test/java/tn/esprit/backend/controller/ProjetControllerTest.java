package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService projetService;

    @InjectMocks
    ProjetController controller;

    @Test
    void add_shouldMapDtoAndReturnSaved() {
        when(projetService.addProjet(any(Projet.class))).thenAnswer(i -> i.getArgument(0));

        Projet result = controller.addProjet(new ProjetDTO(null, "Devops"));

        assertEquals("Devops", result.getSujet());
    }

    @Test
    void update_shouldMapDtoAndReturnUpdated() {
        when(projetService.updateProjet(any(Projet.class))).thenAnswer(i -> i.getArgument(0));

        Projet result = controller.updateProjet(new ProjetDTO(1L, "Maj"));

        assertEquals(1L, result.getId());
        assertEquals("Maj", result.getSujet());
    }

    @Test
    void delete_shouldCallService() {
        controller.deleteProjet(1L);

        verify(projetService).deleteProjet(1L);
    }

    @Test
    void getById_shouldReturnProjet() {
        Projet p = new Projet();
        p.setId(1L);
        when(projetService.getProjetById(1L)).thenReturn(p);

        assertEquals(1L, controller.getProjetById(1L).getId());
    }

    @Test
    void getAll_shouldReturnList() {
        when(projetService.getAllProjets()).thenReturn(List.of(new Projet(), new Projet()));

        assertEquals(2, controller.getAllProjets().size());
    }
}
