package com.planpoint.registration.infrastructure.repository;

import com.planpoint.registration.infrastructure.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImageRepository extends JpaRepository<Image, Long> {
}
