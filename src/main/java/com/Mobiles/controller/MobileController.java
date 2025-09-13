package com.Mobiles.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GlobalExceptionhandler.Colornotfoundexception;
import com.GlobalExceptionhandler.NameNotFoundException;
import com.GlobalExceptionhandler.PriceNotFoundException;
import com.Mobiles.Entity.MobileEntity;
import com.Mobiles.Service.MobileService;

@RestController
@RequestMapping(value="/mob/api")

public class MobileController {

	@Autowired
	MobileService ms;
	
	@PostMapping(value="/postvalue") 
	public String postAll(@RequestBody List<MobileEntity> a) {
		return ms.postAll(a);
	}	
	
	@GetMapping(value="/getvalue") 
		public List<MobileEntity> getAll() {
			return ms.getAll();
		}
	
	@GetMapping(value="/findvalue/{a}") 
	public MobileEntity findById1(@PathVariable Integer a) {
		return ms.findById1(a);
	
}
	
	@PutMapping(value="/updatevalue/{id}") 
	public String putValue1(@RequestBody MobileEntity m,@PathVariable Integer id) {
		return ms.putValue(m,id);
	
}
	@PatchMapping(value="/patchupdatevalue/{id}") 
	public String patchValue(@RequestBody MobileEntity m,@PathVariable Integer id) {
		return ms.patchValue(m,id);
	
}
	@DeleteMapping(value="/deletevalue/{id}")
	public String deleteValue1(@PathVariable Integer id) {
		return ms.deleteValue1(id);
	
	}
	@GetMapping(value="/getmax") 		
	public MobileEntity getmax() {
		return ms.getmax();
	}
	
	@GetMapping(value="/getmin") 		
	public MobileEntity getmin() {
		return ms.getmin();
		}
	@GetMapping(value="/sortedvalue") 
	public List <MobileEntity> getSort() {
		return ms.getSort();
	
	}
	@GetMapping(value="/getcount")
	public Long getCount() {
		return ms.getCount();
	}
	
	@GetMapping(value="/getmaxi") 
	public Integer getMaxi() {
		return ms.getMaxi();
	}
	
	
	@GetMapping(value="/getMaximumdetails/{a}/{b}")
	public List<MobileEntity> getmaximum(@PathVariable Integer a,@PathVariable Integer b) {
		return ms.getMaximum(a,b);
	}
	
	@GetMapping(value="/getsinglepath/{a}") 
	public Integer getSinglemax(Integer a) {
		return ms.getSinglemax(a);
	}
	
	@GetMapping(value="/getvalueusingjpa/{a}") 
	public List<String> getjpql(@PathVariable Integer a) {
		return  ms.getjpql(a); 
	}
    
	@GetMapping(value="/getExceptvalue/{a}") 
	public List<MobileEntity> getExcept(@PathVariable String a) throws NameNotFoundException {
		return ms.getExcept(a);
	}
	
	@GetMapping(value="/getExceptpricevalue/{b}") 
	public List<MobileEntity> getExceptprice(@PathVariable Integer b) throws PriceNotFoundException {
		return ms.getExceptprice(b);
	}
	
	@GetMapping(value="/getExceptcolorvalue/{b}") 
	public List<MobileEntity> getExceptcolor(@PathVariable String b) throws Colornotfoundexception {
		return ms.getExceptcolor(b);
	}
		
	}
	
	

