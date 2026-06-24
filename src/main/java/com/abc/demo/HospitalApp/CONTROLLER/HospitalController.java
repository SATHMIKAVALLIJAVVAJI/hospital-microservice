package com.abc.demo.HospitalApp.CONTROLLER;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.demo.HospitalApp.ENTITY.HospitalEntity;
import com.abc.demo.HospitalApp.SERVICE.HospitalService;


@RestController
@RequestMapping("/hospital")
public class HospitalController {
	@Autowired
	HospitalService hospitalService;
	
	@PostMapping("/create")
	public HospitalEntity recieveData(@RequestBody HospitalEntity hospitalDetails)
	{
//		give these details to service layer
		
		System.out.println(hospitalDetails.getHospitalId());
		System.out.println(hospitalDetails.getHospitalName());
		System.out.println(hospitalDetails.getHospitalLocation());
		
		System.out.println("Received Successfully");
	
	    return hospitalService.CreateHospital(hospitalDetails);
		
	}
	@GetMapping("/readall")
	public List<HospitalEntity>getAlldoctors(){
		return hospitalService.readAllHospitals();
		
	}
	@GetMapping("/{id}")
	public HospitalEntity getdoctorid(@PathVariable int id) {
		return hospitalService.readParticularhospital(id);
	}
	@GetMapping("/delete/{id}")
	public String deleteDoctor(@PathVariable int id)
	{
	    hospitalService.deleteParticularhospital(id);
	    return "Deleted Successfully";
	}
	
	
}
