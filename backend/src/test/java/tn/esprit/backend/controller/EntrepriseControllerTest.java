package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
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
    void add_shouldMapDtoAndReturnSaved() {
        when(entrepriseService.addEntreprise(any(Entreprise.class))).thenAnswer(i -> i.getArgument(0));

        Entreprise result = controller.addEntreprise(new EntrepriseDTO(null, "Esprit", "Tunis"));

        assertEquals("Esprit", result.getNom());
        assertEquals("Tunis", result.getAdresse());
    }

    @Test
    void update_shouldMapDtoAndReturnUpdated() {
        when(entrepriseService.updateEntreprise(any(Entreprise.class))).thenAnswer(i -> i.getArgument(0));

        Entreprise result = controller.updateEntreprise(new EntrepriseDTO(1L, "Maj", "Ariana"));

        assertEquals(1L, result.getId());
        assertEquals("Maj", result.getNom());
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
