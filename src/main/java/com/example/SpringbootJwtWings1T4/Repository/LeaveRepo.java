package com.example.SpringbootJwtWings1T4.Repository;

import com.example.SpringbootJwtWings1T4.Model.Leave;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveRepo extends JpaRepository<Leave, Integer> {
    List<Leave> findByUserId(int id);

    List<Leave> findByNoOfDaysGreaterThan(int noOfDays);
}
