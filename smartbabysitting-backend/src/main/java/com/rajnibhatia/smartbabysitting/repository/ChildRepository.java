package com.rajnibhatia.smartbabysitting.repository;

import com.rajnibhatia.smartbabysitting.model.Child;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChildRepository extends JpaRepository<Child, Long> {
}

