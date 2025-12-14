package com.example.SpringbootJwtWings1T4.Service;


import com.example.SpringbootJwtWings1T4.Model.*;
import com.example.SpringbootJwtWings1T4.Repository.LeaveRepo;
import com.example.SpringbootJwtWings1T4.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
 public class LeaveService {

    @Autowired
    LeaveRepo leaveRepo;

    @Autowired
    UserRepo userRepo;

    public ResponseEntity<Object> addLeaveRequest ( String username, LeaveRequest leaveRequest) {

        try{

            Optional<User> userOptional = getUserFromUserName(username);
          if(userOptional.isEmpty()){
              return ResponseEntity.status(404).body("User does not exist : leaveService");
          }

            User userdb = userOptional.get();
            Role userdbRole = userdb.getRole();

            if(!userdbRole.getRoleName().equals("USER")){
                return  ResponseEntity.status(401).body("UnAuthorized : LeaveService");

            }

            Leave leave = new Leave();
            leave.setApplied_on(leaveRequest.getApplied_on());
            leave.setCategory(leaveRequest.getCategory());
            leave.setDescription(leaveRequest.getDescription());
            leave.setNoOfDays(leaveRequest.getNoOfDays());
            leave.setStatus(Status.PENDING);
            leave.setUser(userdb);

            Leave leave1 = leaveRepo.save(leave);
            if(leave1.getId()==0){
                return ResponseEntity.status(401).body("Leave request did not saved in db");


            }

            return ResponseEntity.status(201).body(leave1);


        } catch (Exception e) {
             return ResponseEntity.status(500).body("error in server" +e.getMessage());
        }
     }

    public ResponseEntity<Object> updateUserComment(String username,int leaveId, String comment) {

        try{

            Optional<User> userOptional = getUserFromUserName(username);
            if(userOptional.isEmpty()){
                return ResponseEntity.status(404).body("User does not exist : leaveService");
            }

            User userdb = userOptional.get();
            Role userdbRole = userdb.getRole();

            if(!userdbRole.getRoleName().equals("USER")){
                return  ResponseEntity.status(401).body("UnAuthorized : LeaveService");

            }

            Optional<Leave> leaveOptional = leaveRepo.findById(leaveId);
            if(leaveOptional.isEmpty()){
                return ResponseEntity.status(401).body("Leave does not exist for this leave id");
            }

            if(!userdb.getEmail().equals(leaveOptional.get().getUser().getEmail()))
            {
                return ResponseEntity.status(401).body("This leave does not belongs to this user");
            }

           Leave updateLeave = leaveOptional.get();
            updateLeave.setDescription(comment);

            Leave updatedleavecomment = leaveRepo.save(updateLeave);

            return ResponseEntity.status(201).body(updatedleavecomment);

        } catch (Exception e) {
            return ResponseEntity.status(500).body("error in server" +e.getMessage());
        }
    }

    public ResponseEntity<Object> getLeaves(String username) {
        try{

            Optional<User> userOptional = getUserFromUserName(username);
            if(userOptional.isEmpty()){
                return ResponseEntity.status(404).body("User does not exist : leaveService");
            }

            User userdb = userOptional.get();
            Role userdbRole = userdb.getRole();

            if(userdbRole.getRoleName().equals("ADMIN")){
                return  ResponseEntity.ok(leaveRepo.findAll());

            } else if (userdbRole.getRoleName().equals("USER")) {
                return  ResponseEntity.ok(leaveRepo.findByUserId(userdb.getId()));

            }
            else {
                return  ResponseEntity.status(401).body("UnAuthorized : LeaveService");

            }

        } catch (Exception e) {
            return ResponseEntity.status(500).body("error in server" +e.getMessage());
        }
     }

    public ResponseEntity<Object> updateLeaveStatus( String username,int leaveId, String status) {
        try{

            Optional<User> userOptional = getUserFromUserName(username);
            if(userOptional.isEmpty()){
                return ResponseEntity.status(404).body("User does not exist : leaveService");
            }

            User userdb = userOptional.get();
            Role userdbRole = userdb.getRole();

            if(!userdbRole.getRoleName().equals("ADMIN")){
                return  ResponseEntity.status(401).body("UnAuthorized : LeaveService");

            }

            Optional<Leave> leaveOptional = leaveRepo.findById(leaveId);
            if(leaveOptional.isEmpty()){
                return ResponseEntity.status(401).body("Leave does not exist for this leave id");
            }

            if(!userdb.getEmail().equals(leaveOptional.get().getUser().getEmail()))
            {
                return ResponseEntity.status(401).body("This leave does not belongs to this user");
            }

            Leave updateStatus = leaveOptional.get();

            if(!(status.equalsIgnoreCase("Approved") ||status.equalsIgnoreCase("REJECTED"))){
                return ResponseEntity.status(401).body("Invalid status : Leaveservice");
            }
            updateStatus.setStatus(Status.valueOf(status.toUpperCase()));

            Leave updatedStatusSaved = leaveRepo.save(updateStatus);

            return ResponseEntity.ok(updatedStatusSaved);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("error in server" +e.getMessage());
        }

     }

    public ResponseEntity<Object> deleteLeave(String username,int id) {

        try{

            Optional<User> userOptional = getUserFromUserName(username);
            if(userOptional.isEmpty()){
                return ResponseEntity.status(404).body("User does not exist : leaveService");
            }

            User userdb = userOptional.get();
            Role userdbRole = userdb.getRole();

            if(!userdbRole.getRoleName().equals("ADMIN")){
                return  ResponseEntity.status(401).body("UnAuthorized : LeaveService");

            }

            Optional<Leave> leaveOptional = leaveRepo.findById(id);
            if(leaveOptional.isEmpty()){
                return ResponseEntity.status(401).body("Leave Does Not Exist : LeaveService");
            }

            leaveRepo.deleteById(id);
            return ResponseEntity.ok("Leave successfully deleted");

        } catch (Exception e) {
            return ResponseEntity.status(500).body("error in server" +e.getMessage());
        }

     }

    public ResponseEntity<Object> getLeaveByNoOfDays(String username,int noOfDays) {

        try{

            Optional<User> userOptional = getUserFromUserName(username);
            if(userOptional.isEmpty()){
                return ResponseEntity.status(404).body("User does not exist : leaveService");
            }

            User userdb = userOptional.get();
            Role userdbRole = userdb.getRole();

            if(!userdbRole.getRoleName().equals("ADMIN")){
                return  ResponseEntity.status(401).body("UnAuthorized : LeaveService");

            }

            List<Leave> leaveList = leaveRepo.findByNoOfDaysGreaterThan(noOfDays);
            if(leaveList.isEmpty()){
                return  ResponseEntity.status(401).body("No leaves exist greater than the giver days");
            }

            return ResponseEntity.ok(leaveList);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("error in server" +e.getMessage());
        }
     }

    private Optional<User> getUserFromUserName(String username){
        return userRepo.findByEmail( username);
    }
}

