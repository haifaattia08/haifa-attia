package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl service;

    @Test
    void addProjetDetaille_shouldSave() {
        ProjetDetaille pd = new ProjetDetaille();
        pd.setDescription("Desc");
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        assertEquals("Desc", service.addProjetDetaille(pd).getDescription());
    }

    @Test
    void updateProjetDetaille_shouldSave() {
        ProjetDetaille pd = new ProjetDetaille();
        pd.setTechnologie("Java");
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        assertEquals("Java", service.updateProjetDetaille(pd).getTechnologie());
    }

    @Test
    void deleteProjetDetaille_shouldCallDeleteById() {
        service.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleById_found() {
        ProjetDetaille pd = new ProjetDetaille();
        pd.setId(1L);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));

        assertEquals(1L, service.getProjetDetailleById(1L).getId());
    }

    @Test
    void getProjetDetailleById_notFound_returnsNull() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles_shouldReturnList() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, service.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet_shouldReturnList() {
        when(projetDetailleRepository.findByProjetId(1L)).thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, service.getProjetDetaillesByProjet(1L).size());
    }

    @Test
    void assignProjetDetailleToProjet_shouldSetProjet() {
        ProjetDetaille pd = new ProjetDetaille();
        Projet projet = new Projet();
        projet.setSujet("Devops");
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        ProjetDetaille result = service.assignProjetDetailleToProjet(1L, 2L);

        assertEquals("Devops", result.getProjet().getSujet());
    }
}

