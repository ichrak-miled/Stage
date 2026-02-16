package com.example.gestion_des_documents.Services;

import com.example.gestion_des_documents.models.Chauffeur;
import com.example.gestion_des_documents.repositories.ChauffeurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ChauffeurService {
    @Autowired
    private ChauffeurRepository chauffeurRepository;

    public List<Chauffeur>getAllChauffeur(){
        return chauffeurRepository.findAll();
    }

    public Chauffeur saveChauffeur(Chauffeur c){
        return chauffeurRepository.save(c);
    }

    public Chauffeur getChauffeurById(Long id){
        return chauffeurRepository.findById(id).orElse(null);
    }
    public Chauffeur getChauffeurByCin(String cin ) {
        return chauffeurRepository.findByCin(cin);
    }

    public void deleteChauffeur(Long id){
        chauffeurRepository.deleteById(id);
    }
}
