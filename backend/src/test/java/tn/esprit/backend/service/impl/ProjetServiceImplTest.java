package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl service;

    @Test
    void addProjet_shouldSave() {
        Projet p = new Projet();
        p.setSujet("Devops");
        when(projetRepository.save(p)).thenReturn(p);

        assertEquals("Devops", service.addProjet(p).getSujet());
    }

    @Test
    void updateProjet_shouldSave() {
        Projet p = new Projet();
        p.setSujet("Maj");
        when(projetRepository.save(p)).thenReturn(p);

        assertEquals("Maj", service.updateProjet(p).getSujet());
    }

    @Test
    void deleteProjet_shouldCallDeleteById() {
        service.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById_found() {
        Projet p = new Projet();
        p.setId(1L);
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));

        assertEquals(1L, service.getProjetById(1L).getId());
    }

    @Test
    void getProjetById_notFound_returnsNull() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getProjetById(99L));
    }

    @Test
    void getAllProjets_shouldReturnList() {
        when(projetRepository.findAll()).thenReturn(List.of(new Projet(), new Projet()));

        assertEquals(2, service.getAllProjets().size());
    }
}
