package com.example.schoolmanagementsystem.Service;

import com.example.schoolmanagementsystem.Api.ApiException;
import com.example.schoolmanagementsystem.DTO.AddressDTO;
import com.example.schoolmanagementsystem.Model.Address;
import com.example.schoolmanagementsystem.Model.Teacher;
import com.example.schoolmanagementsystem.Repository.AddressRepository;
import com.example.schoolmanagementsystem.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public List<Address>getAllAddresses(){
        return addressRepository.findAll();
    }

    public void addAddress(AddressDTO addressDTO){

        Teacher teacher = teacherRepository.findTeacherById(addressDTO.getUserId());

        if(teacher==null){
            throw new ApiException("teacher not found");
        }

        Address address = new Address();
        address.setArea(addressDTO.getArea());
        address.setStreet(addressDTO.getStreet());
        address.setBuildingNumber(addressDTO.getBuildingNumber());
        address.setTeacher(teacher);

        addressRepository.save(address);
    }

    public void updateAddress(AddressDTO addressDTO){

        Address address = addressRepository.findAddressById(addressDTO.getUserId());

        if(address==null){
            throw new ApiException("address not found");
        }
        Teacher teacher = teacherRepository.findTeacherById(addressDTO.getUserId());

        if(teacher==null){
            throw new ApiException("teacher not found");
        }

        address.setArea(addressDTO.getArea());
        address.setStreet(addressDTO.getStreet());
        address.setBuildingNumber(addressDTO.getBuildingNumber());
        address.setTeacher(teacher);

        addressRepository.save(address);
    }

    public void deleteAddress(Integer id){
        Address address = addressRepository.findAddressById(id);
        if(address==null) {
            throw new ApiException("address not found");
        }

        addressRepository.delete(address);
    }

}
