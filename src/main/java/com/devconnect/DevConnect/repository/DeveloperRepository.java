package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Developer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DeveloperRepository extends JpaRepository<Developer, Long> {

    boolean existsByEmailOrPhoneNumber(String email, String phoneNumber);

    boolean existsByEmailAndDeveloperIdNot(String email, Long id);

    boolean existsByPhoneNumberAndDeveloperIdNot(String phoneNumber, Long id);

    List<Developer> findAllByOrderByNameAsc();

    List<Developer> findDistinctBySkillsNameIgnoreCaseOrderByNameAsc(String skill);
}
