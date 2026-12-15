package com.ousl.sheild_mutual_insurance.claimmanager.controller;

import com.ousl.sheild_mutual_insurance.claimmanager.dto.ApiDtos.*;
import com.ousl.sheild_mutual_insurance.claimmanager.service.ClaimService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.List;
@RestController @RequestMapping("/api/claim-manager")
public class ClaimController {
 private final ClaimService service;
 public ClaimController(ClaimService service){this.service=service;}
 @PostMapping("/set_claim") 
 public ResponseEntity<Registration> 
 register(@Valid @RequestBody SetClaim req) {
  var r=service.register(req); 
  return ResponseEntity.status(r.claimId()==null?HttpStatus.UNPROCESSABLE_CONTENT:HttpStatus.CREATED).body(r);
 }

 @PostMapping("/get_claim_status") 
 public ClaimView status(
    @Valid 
    @RequestBody 
    ClaimId req
){return service.status(req);}


 @PostMapping("/get_claim_status_history") 
 public List<HistoryView> 
 history(
    @Valid 
    @RequestBody 
    ClaimId req
){return service.history(req);}

}
