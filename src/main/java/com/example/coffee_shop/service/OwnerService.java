package com.example.coffee_shop.service;
import com.example.coffee_shop.model.Owner;
import com.example.coffee_shop.repository.OwnerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OwnerService {
    private final OwnerRepository ownerRepository;
    public OwnerService(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    public List<Owner > getAllOwner() {
        return ownerRepository.findAll();
    }

    public Optional<Owner> getownerById(Long ownerId) {
        return ownerRepository.findById(ownerId);
    }
    public Owner createowner(Owner owner){
        return  ownerRepository.save(owner);
    }

    public Owner updateowner(Long id, Owner ownerDetail) {
        return ownerRepository.findById(id)
                .map(owner -> {
                    owner.setFirstName(ownerDetail.getFirstName());
                    owner.setLastName(ownerDetail.getLastName());
                    owner.setGender(ownerDetail.getGender());
                    owner.setPosition(ownerDetail.getPosition());
                    owner.setAddress(ownerDetail.getAddress());
                    owner.setPhone(ownerDetail.getPhone());
                    return ownerRepository.save(owner);

                })
                .orElseThrow(() -> new RuntimeException("owner not found"));

    }
    public void deleteowner(Long ownerId) {
        ownerRepository.deleteById(ownerId);
    }
}
