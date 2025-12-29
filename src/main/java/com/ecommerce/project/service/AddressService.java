package com.ecommerce.project.service;

import com.ecommerce.project.model.User;
import com.ecommerce.project.payload.AddressDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface AddressService {
    AddressDTO createAddress(AddressDTO addressDTO, User user);
    List<AddressDTO> getAllAddresses();
    AddressDTO findAddressesById(Long addressId);
    List<AddressDTO> findUserAddresses(User user);
    AddressDTO updateAddress(@Valid AddressDTO addressDTO, Long addressId);
    String deleteAddress(Long addressId);
}
