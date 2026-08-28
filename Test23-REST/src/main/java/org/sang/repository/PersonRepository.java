package org.sang.repository;

import org.sang.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created by sang on 2017/1/4.
 */
@Repository
public interface PersonRepository extends JpaRepository<Person, Long>{
}
