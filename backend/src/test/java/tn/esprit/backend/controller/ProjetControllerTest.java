package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
    void add_shouldReturnSaved() {
        Projet p = new Projet();
        p.setSujet("Devops");
        when(projetService.addProjet(p)).thenReturn(p);

        assertEquals("Devops", controller.addProjet(p).getSujet());
    }

    @Test
    void update_shouldReturnUpdated() {
        Projet p = new Projet();
        p.setSujet("Maj");
        when(projetService.updateProjet(p)).thenReturn(p);

        assertEquals("Maj", controller.updateProjet(p).getSujet());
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
