package com.spms.repository;

import com.spms.entity.MockTest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MockTestRepository
        extends JpaRepository<MockTest, Long> {

}
