package com.Mobiles.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GlobalExceptionhandler.Colornotfoundexception;
import com.GlobalExceptionhandler.NameNotFoundException;
import com.GlobalExceptionhandler.PriceNotFoundException;
import com.Mobiles.Entity.MobileEntity;
import com.Mobiles.doa.Mobiledoa;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;









@Service
public class MobileService {

@Autowired 
Mobiledoa md;

public String postAll(List<MobileEntity>a) {
	return md.postAll(a);
}
public List<MobileEntity> getAll() {
return md.getAll();
}
public MobileEntity findById1(Integer a) {
	
	return md.findById1(a);
}
	
public String putValue(MobileEntity m,Integer id) {
	return md.putValue(m,id);
}

public String patchValue(MobileEntity m,Integer id) {
	return md.patchValue(m,id);
}
public String deleteValue1(Integer id) {
	return md.deleteValue1(id);
}

public MobileEntity getmax() {
	List <MobileEntity> x=md.getAll();
	return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
}
public MobileEntity getmin() {
	List<MobileEntity> x=md.getAll();
	return x.stream().min(Comparator.comparing(MobileEntity::getPrice)).get();
}
public List<MobileEntity> getSort() {
 List<MobileEntity> x=md.getAll();
	return x.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
}

public Long getCount() {
	List<MobileEntity> c=md.getAll();
	return c.stream().map(x -> x.getColor()).count();
}
public List<MobileEntity> getMaximum(Integer a,Integer b) {
	return md.getMaximum(a,b);
}
public Integer getMaxi() {
	return md.getMaxi();
}


public Integer getSinglemax(Integer a) {
	return md.getSingleMax(a);
}
public List<String> getjpql(Integer a) {
	return md.getjpql(a);
}
public List<MobileEntity> getExcept(String a) throws NameNotFoundException {
 List<MobileEntity> x=md.getExcept(a);
 if(x.isEmpty()){
	 throw new NameNotFoundException("Not Found");
 }
 else {
	 return md.getExcept(a);
 }
}
public List<MobileEntity> getExceptprice(Integer b) throws PriceNotFoundException {
	List<MobileEntity> m =md.getExceptprice(b);
	if(m.isEmpty()) {
		throw new PriceNotFoundException("Price Not Found");
	}
	else {
		return md.getExceptprice(b);
	}
}
public List<MobileEntity> getExceptcolor(String b) throws Colornotfoundexception { 
	List<MobileEntity> c=md.getExceptcolor(b);
	if(c.isEmpty()) {
		throw new Colornotfoundexception("Color not found");
	}
	else {
		return md.getExceptcolor(b);
	}
}
}