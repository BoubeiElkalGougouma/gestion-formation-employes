package com.boubeidev;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/responsable_formations")
public class ResponsableFormationController {
  private final ResponsableFormationRepository responsableFormationRepository;
  private final ResponsableFormationService responsableFormationService;

  public ResponsableFormationController(ResponsableFormationRepository responsableFormationRepository, ResponsableFormationService responsableFormationService) {
    this.responsableFormationRepository =  responsableFormationRepository;
    this.responsableFormationService = responsableFormationService;
  }

  @GetMapping
  public List <ResponsableFormation> getResponsable(){
//    return  List.of(
//      new ResponsableFormation(
//        1,
//          "Jean",
//        "Mbaïbarem",
//        "Chef de service d'appûi et conseil",
//        "mbaïbarem@gmail.com"
//      ),
//
//      new ResponsableFormation(
//        2,
//        "Paul",
//        "Djepatayom",
//        "Chef de service d'appûi et conseil",
//        "djepatayom@gmail.com"
//      ),
//      new ResponsableFormation(
//        3,
//        "Matthieu",
//        "Ngolo",
//        "Chef de service d'appûi et conseil",
//        "mattieungolo@gmail.com"
//      )
//    );
    return responsableFormationService.getAllResponsableFormation();
  }

  @GetMapping("/{id}")
  public ResponsableFormation getResponsableById(@PathVariable Integer id){
    return responsableFormationService.getResponsableFormationById(id);
  }

  @PostMapping
  public void ajouterNouveauResponsableFormation(@RequestBody List<ResponsableFormation> responsableFormation){
    responsableFormationService.insererResponsableFormation(responsableFormation);
  }

  @PutMapping("/{id}")
  public  ResponsableFormation miseAJourResponsableF(@PathVariable Integer id, @RequestBody ResponsableFormation responsableFormation){
    return responsableFormationService.miseAJourResponsableFormation(id,responsableFormation);
  }

  @DeleteMapping("/{id}")
  public void supprimerResponsableF(@PathVariable Integer id){
    responsableFormationService.supprimerResponsableFormation(id);
  }
}
