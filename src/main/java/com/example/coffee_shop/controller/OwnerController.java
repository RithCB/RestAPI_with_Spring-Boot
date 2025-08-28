package com.example.coffee_shop.controller;

import com.example.coffee_shop.model.Owner;

import com.example.coffee_shop.service.OwnerService;
import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {
        private final OwnerService ownerService;

       public OwnerController(OwnerService ownerService) {
           this.ownerService = ownerService;
       }

        @GetMapping
        public List<Owner> getAllowners(){
            return ownerService.getAllOwner();
        }

        @GetMapping("/{id}")
        public Owner getownerById(@PathVariable Long id){
            return ownerService.getownerById(id)
                    .orElseThrow(() -> new RuntimeException("owner not found"));

        }

        @PostMapping
        public Owner createowner(@RequestBody Owner owner){
            return ownerService.createowner(owner);
        }

        @PutMapping("/{id}")
        public Owner updateowner(@PathVariable Long id, @RequestBody Owner owner){
            return ownerService.updateowner(id, owner);
        }

        @DeleteMapping("/{id}")
        public void deleteowner(@PathVariable Long id){
            ownerService.deleteowner(id);
        }
    
}
