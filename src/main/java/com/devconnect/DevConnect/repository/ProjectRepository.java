package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findAllByOrderByProjectTitleAsc();

    List<Project> findDistinctByTechStackNameIgnoreCaseOrderByProjectTitleAsc(String skill);

    @Query("SELECT DISTINCT p FROM Project p LEFT JOIN p.members m " +
            "WHERE p.owner.developerId = :id OR m.developer.developerId = :id " +
            "ORDER BY p.projectTitle")
    List<Project> findByDeveloperId(@Param("id") Long id);
}
