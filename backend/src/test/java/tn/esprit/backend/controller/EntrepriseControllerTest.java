package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService entrepriseService;

    @InjectMocks
    EntrepriseController controller;

    @Test
    void add_shouldReturnSaved() {
        Entreprise e = new Entreprise();
        e.setNom("Esprit");
        when(entrepriseService.addEntreprise(e)).thenReturn(e);

        assertEquals("Esprit", controller.addEntreprise(e).getNom());
    }

    @Test
    void update_shouldReturnUpdated() {
        Entreprise e = new Entreprise();
        e.setNom("Maj");
        when(entrepriseService.updateEntreprise(e)).thenReturn(e);

        assertEquals("Maj", controller.updateEntreprise(e).getNom());
    }

    @Test
    void delete_shouldCallService() {
        controller.deleteEntreprise(1L);

        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void getById_shouldReturnEntreprise() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(e);

        assertEquals(1L, controller.getEntrepriseById(1L).getId());
    }

    @Test
    void getAll_shouldReturnList() {
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(new Entreprise(), new Entreprise()));

        assertEquals(2, controller.getAllEntreprises().size());
    }
}
