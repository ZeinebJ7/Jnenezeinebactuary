
package tn.esprit.autoloc.zeinebjneneactuary.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.zeinebjneneactuary.domain.*;
import tn.esprit.autoloc.zeinebjneneactuary.repository.*;
import tn.esprit.autoloc.zeinebjneneactuary.service.interfaces.IEmployeService;

import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    EmployeRepository employeRepository;
    AgenceRepository agenceRepository;

    public Set<Employe> retrieveAllEmployes() {
        return new HashSet<>(employeRepository.findAll());
    }

    public Employe retrieveEmployeById(Long id) {
        return employeRepository.findById(id).get();
    }

    public Employe addEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    public Employe updateEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    public void deleteEmploye(Long id) {
        employeRepository.deleteById(id);
    }

    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye).get();
        employe.setAgence(null);
        return employeRepository.save(employe);
    }

    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye).get();
        Agence agence = agenceRepository.findById(idAgence).get();

        if (employe.getAgence() != null) {
            throw new RuntimeException("Employe déjà affecté à une agence");
        }

        employe.setAgence(agence);
        return employeRepository.save(employe);
    }
}
