package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;
    @Mock
    EntrepriseRepository entrepriseRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl service;

    @Test
    void addEquipe_shouldSave() {
        Equipe e = new Equipe();
        e.setNom("Alpha");
        when(equipeRepository.save(e)).thenReturn(e);

        assertEquals("Alpha", service.addEquipe(e).getNom());
    }

    @Test
    void updateEquipe_shouldSave() {
        Equipe e = new Equipe();
        e.setNom("Beta");
        when(equipeRepository.save(e)).thenReturn(e);

        assertEquals("Beta", service.updateEquipe(e).getNom());
    }

    @Test
    void deleteEquipe_shouldCallDeleteById() {
        service.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById_found() {
        Equipe e = new Equipe();
        e.setId(1L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));

        assertEquals(1L, service.getEquipeById(1L).getId());
    }

    @Test
    void getEquipeById_notFound_returnsNull() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getEquipeById(99L));
    }

    @Test
    void getAllEquipes_shouldReturnList() {
        when(equipeRepository.findAll()).thenReturn(List.of(new Equipe(), new Equipe()));

        assertEquals(2, service.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise_shouldReturnList() {
        when(equipeRepository.findByEntrepriseId(1L)).thenReturn(List.of(new Equipe()));

        assertEquals(1, service.getEquipesByEntreprise(1L).size());
    }

    @Test
    void assignEquipeToEntreprise_shouldSetEntreprise() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();
        entreprise.setNom("Esprit");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = service.assignEquipeToEntreprise(1L, 2L);

        assertEquals("Esprit", result.getEntreprise().getNom());
    }

    @Test
    void assignEquipeToProjet_shouldAddProjet() {
        Equipe equipe = new Equipe();
        Projet projet = new Projet();
        projet.setSujet("Devops");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = service.assignEquipeToProjet(1L, 3L);

        assertEquals(1, result.getProjets().size());
    }
}
