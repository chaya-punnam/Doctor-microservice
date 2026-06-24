package com.abc.demo.DoctorApp.SERVICE;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
//import org.springframework.web.reactive.function.client.WebClient;

import com.abc.demo.DoctorApp.DTO.DoctorDTO;
import com.abc.demo.DoctorApp.DTO.HospitalDTO;
import com.abc.demo.DoctorApp.ENTITY.DoctorEntity;
import com.abc.demo.DoctorApp.REPOSITORY.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private RestTemplate template;
    
//    @Autowired
//    private WebClient webclient;

    // Create Doctor
    public void createDoctor(DoctorEntity doctorDetails) {

        doctorRepository.save(doctorDetails);
    }

    // Read All Doctors
    public List<DoctorEntity> readAllDoctors() {

        return doctorRepository.findAll();
    }

    // Read Particular Doctor using RestTemplate
    
    public DoctorDTO readParticularDoctor(Integer doctorId) {

        DoctorEntity doctorInfo =
                doctorRepository.findById(doctorId).get();

        Integer receivedHospitalId =
                doctorInfo.getHospitalId();

       // RestTemplate template = new RestTemplate();

        HospitalDTO hospitalDetail =
                template.getForObject(
                        "http://HospitalApp/hospital/" + receivedHospitalId,
                        HospitalDTO.class);

        DoctorDTO dto = new DoctorDTO();

        dto.setDoctorId(doctorInfo.getDoctorId());
        dto.setDoctorName(doctorInfo.getDoctorName());
        dto.setDoctorAge(doctorInfo.getDoctorAge());
        dto.setDoctorSpeciality(doctorInfo.getDoctorSpeciality());

        dto.setHospitalId(hospitalDetail.getHospitalId());
        dto.setHospitalName(hospitalDetail.getHospitalName());
        dto.setHospitalLocation(hospitalDetail.getHospitalLocation());

        return dto;
    }
    

//    // Read Particular Doctor using Webclient
//    
//    public DoctorDTO readParticularDoctor(Integer doctorId) {
//
//        DoctorEntity doctorInfo =
//                doctorRepository.findById(doctorId).get();
//
//        Integer receivedHospitalId =
//                doctorInfo.getHospitalId();
//        
//        HospitalDTO hospitalDetails=WebClient
//        		.create().get()
//        		.uri("http://localhost:8081/hospital/" + receivedHospitalId)
//        		.retrieve().bodyToMono(HospitalDTO.class).block();
//        DoctorDTO dto = new DoctorDTO();
//
//        dto.setDoctorId(doctorInfo.getDoctorId());
//        dto.setDoctorName(doctorInfo.getDoctorName());
//        dto.setDoctorAge(doctorInfo.getDoctorAge());
//        dto.setDoctorSpeciality(doctorInfo.getDoctorSpeciality());
//
//        dto.setHospitalId(hospitalDetails.getHospitalId());
//        dto.setHospitalName(hospitalDetails.getHospitalName());
//        dto.setHospitalLocation(hospitalDetails.getHospitalLocation());
//
//        return dto;
//    }
//
//    
    // Delete Doctor
    public String deleteParticularDoctor(Integer doctorId) {

        doctorRepository.deleteById(doctorId);

        return "Doctor Deleted Successfully";
    }
}