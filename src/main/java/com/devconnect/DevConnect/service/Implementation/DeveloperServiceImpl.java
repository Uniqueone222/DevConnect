package com.devconnect.DevConnect.service.Implementation;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.Interface.DeveloperService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        return developerRepository.findAll();
    }

    @Override
    public Developer getDeveloperByID(Long developerId) {
        return developerRepository.findById(developerId).orElse(null);
    }

    @Override
    public List<Developer> getDevelopersBySkill(String skill) {
        return developerRepository.findDevelopersBySkill(skill);
    }

    @Override
    @Transactional
    public Developer addDeveloper(Developer newDeveloper) {
        if (developerRepository.findByEmailOrPhoneNumber(
                newDeveloper.getEmail(), newDeveloper.getPhoneNumber()).isPresent()) {
            return null;
        }

        newDeveloper.setDeveloperId(null);
        newDeveloper.addSkill("JavaScript");
        newDeveloper.addSkill("Python");
        newDeveloper.addSkill("Numpy");

        Developer savedDeveloper = developerRepository.save(newDeveloper);
        if (savedDeveloper.getDeveloperId() > 3) {
            savedDeveloper.addSkill("React");
            savedDeveloper.addSkill("Java");
            return developerRepository.save(savedDeveloper);
        }
        return savedDeveloper;
    }

    @Override
    public Developer replaceDeveloper(Long developerId, Developer newDeveloper) {
        if (!developerRepository.existsById(developerId)) {
            return null;
        }

        newDeveloper.setDeveloperId(developerId);
        return developerRepository.save(newDeveloper);
    }
}