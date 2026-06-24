package com.abc.demo.HospitalApp.SERVICE;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.demo.HospitalApp.ENTITY.HospitalEntity;
import com.abc.demo.HospitalApp.REPOSITORY.HospitalRepository;
@Service
public class HospitalService {
	@Autowired
	HospitalRepository repo;
	public HospitalEntity CreateHospital(HospitalEntity hospital) {
		 return repo.save(hospital);
	}
	public List <HospitalEntity> readAllHospitals()
	{
	
		
		return repo.findAll() ;
		 
	}
	public HospitalEntity readParticularhospital(int id)
	{
		return repo.findById(id).orElse(null);
	}
	
	public void  deleteParticularhospital(int id)
	{
	    repo.deleteById(id);
				
	}
	


}