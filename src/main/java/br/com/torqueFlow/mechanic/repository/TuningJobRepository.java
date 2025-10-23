package br.com.torqueFlow.mechanic.repository;

import br.com.torqueFlow.mechanic.domain.entity.TuningJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TuningJobRepository extends JpaRepository<TuningJob, Long> {
    Optional<TuningJob> findByProcessInstanceId(String processInstanceId);
}
