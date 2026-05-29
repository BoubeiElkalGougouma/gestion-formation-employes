package com.boubeidev;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class ResponsableFormationService {

  private final ResponsableFormationRepository responsableFormationRepository;

  public ResponsableFormationService(ResponsableFormationRepository responsableFormationRepository) {
    this.responsableFormationRepository = responsableFormationRepository;
  }

  public List<ResponsableFormation> getAllResponsableFormation(){
    return responsableFormationRepository.findAll();
  }

  public void insererResponsableFormation(List<ResponsableFormation> responsableFormation){
    responsableFormationRepository.saveAll(responsableFormation);
  }

  public ResponsableFormation getResponsableFormationById(Integer id) {
    return responsableFormationRepository.findById(id).orElseThrow(() -> new IllegalStateException(id + "not found"));
  }

  public  ResponsableFormation miseAJourResponsableFormation(Integer id, ResponsableFormation responsableFormation){
    return responsableFormationRepository.findById(id)
      .map(existResponsableFormation -> {
        existResponsableFormation.setNom(responsableFormation.getNom());
        existResponsableFormation.setPrenom(responsableFormation.getPrenom());
        existResponsableFormation.setEmail(responsableFormation.getEmail());
        existResponsableFormation.setFonction(responsableFormation.getFonction());
        return responsableFormationRepository.save(existResponsableFormation);
      })
      .orElseThrow(() -> new RuntimeException("Responsable non trouvé avec l'id : " + id));
  }

  public void supprimerResponsableFormation(Integer id){
    responsableFormationRepository.deleteById(id);
  }

}
