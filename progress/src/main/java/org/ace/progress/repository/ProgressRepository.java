package org.ace.progress.repository;

import org.ace.progress.model.Progress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface ProgressRepository extends JpaRepository<Progress, Long> {
}
