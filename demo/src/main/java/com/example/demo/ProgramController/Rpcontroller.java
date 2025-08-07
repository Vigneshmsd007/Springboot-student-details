package com.example.demo.ProgramController;
import java.util.*;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Rpentity;
import com.example.demo.Service.Rpservice;

@RequestMapping("/Welcome")
@RestController("/rpcollege")
public class Rpcontroller {
	@Autowired
	Rpservice rs;

	
	@GetMapping("/gets")
	public String method1() {
		return "Hi welcome";		
	}
	@GetMapping("/calls")
	public String method2() {
		return "vignesh Welcome";
	}
	@PostMapping("/postdata")
		public Rpentity method3(@RequestBody Rpentity rp) {
			return rs.method1(rp);
		}
	@GetMapping("/getall")
	public List<Rpentity> method4()
	{
	return rs.method4();
	
	}
	@GetMapping("/getId/{ids}")
	public Optional<Rpentity> method5(@PathVariable (value="ids") int id){
		return rs.method5(id);
	}
	
	@PutMapping("/put/{ids}")
	public Rpentity method6(@RequestBody Rpentity data,@PathVariable(value="ids")int id){
		return rs.method6(data,id);
		
	}
	
	}


