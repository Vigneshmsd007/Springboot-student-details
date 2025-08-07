package com.example.demo.Service;
import java.util.*;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Rpentity;
import com.example.demo.Respository.Rprespository;

@Service
public class Rpservice {

	@Autowired
	Rprespository jr;
	public Rpentity method1(Rpentity rp) {
		return jr.save(rp);
	}
	public List<Rpentity> method4() {
		return jr.findAll();
		}
	public Optional<Rpentity> method5(int id) {
		
		return jr.findById(id);
	}

	
public Rpentity method6(Rpentity newData,int id) {
	Rpentity oldData=jr.findById(id).orElseThrow(()->new NullPointerException("Id is not fount"));
			oldData.setName(newData.getName());
	        oldData.setDepartment(newData.getDepartment());
	        return jr.save(oldData);
	}


}
