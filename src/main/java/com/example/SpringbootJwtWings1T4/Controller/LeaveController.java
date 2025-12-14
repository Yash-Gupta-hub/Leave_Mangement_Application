package com.example.SpringbootJwtWings1T4.Controller;


import com.example.SpringbootJwtWings1T4.Model.LeaveRequest;
import com.example.SpringbootJwtWings1T4.Service.LeaveService;
import com.example.SpringbootJwtWings1T4.util.JwtUtil;
import io.jsonwebtoken.Jwt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    LeaveService leaveService;

    @PostMapping("/user")
    public ResponseEntity<Object> addLeaveRequest( @RequestHeader("Authorization") String authHeader,    @RequestBody LeaveRequest leaveRequest){
        String token = authHeader.substring(7);
        String username = jwtUtil.extractUsername(token);

        return leaveService.addLeaveRequest(username, leaveRequest);
    }

    @PutMapping("/comments")
    public ResponseEntity<Object> updateUserComment(@RequestHeader("Authorization") String authHeader ,@RequestParam int leaveId, @RequestParam String comment){

        String token = authHeader.substring(7);
        String username = jwtUtil.extractUsername(token);

        return leaveService.updateUserComment(username, leaveId, comment);
    }

    @GetMapping("/user")
    public  ResponseEntity<Object> getLeaves(@RequestHeader("Authorization") String authHeader){


        String token = authHeader.substring(7);
        String username = jwtUtil.extractUsername(token);

        return leaveService.getLeaves(username);
    }

    @PutMapping("/status")
    public  ResponseEntity<Object> updateLeaveStatus(@RequestHeader("Authorization") String authHeader, @RequestParam int leaveId, @RequestParam String status){


        String token = authHeader.substring(7);
        String username = jwtUtil.extractUsername(token);

        return leaveService.updateLeaveStatus(username,leaveId, status);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteLeave(@RequestHeader("Authorization") String authHeader, @PathVariable int id){


        String token = authHeader.substring(7);
        String username = jwtUtil.extractUsername(token);

        return leaveService.deleteLeave(username, id);
    }


    @GetMapping("/days")
    public ResponseEntity<Object> getLeaveByNoOfDays(@RequestHeader("Authorization") String authHeader, @RequestParam int noOfDays){

        String token = authHeader.substring(7);
        String username = jwtUtil.extractUsername(token);

        return leaveService.getLeaveByNoOfDays(username, noOfDays);
    }

}
