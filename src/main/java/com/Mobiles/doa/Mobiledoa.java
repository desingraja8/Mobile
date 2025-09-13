package com.Mobiles.doa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.Mobiles.Entity.MobileEntity;
import com.Mobiles.Repository.MobileRepository;
import java.util.List;




@Repository   
public class Mobiledoa {
@Autowired 

MobileRepository mr;

  public String postAll(List<MobileEntity> a) {
	mr.saveAll(a);
	return "Successfully saved";
	
}



public List<MobileEntity> getAll() {
	
	return mr.findAll();
}





public MobileEntity findById1(Integer a) {
	return mr.findById(a).orElse(null);
}

public String putValue(MobileEntity m,Integer id) {
	
	MobileEntity  x=mr.findById(id).get();
	
	x.setBrand(m.getBrand());
	x.setPrice(m.getPrice());
	x.setSize( m.getSize());
	x.setColor(m.getColor());
	mr.save(x);
	
	
	
	return "update successfully";
	
	
	}


public String patchValue(MobileEntity m,Integer id ) {
	MobileEntity b=mr.findById(id).get();
 b.setBrand(m.getBrand());
 mr.save(b);
	
 return "Successfully patched";
	
}


public String deleteValue1(Integer id) {
//MobileEntity m=mr.findById(id).get();
mr.deleteById(id);
return "Deleted successfully";
}

public String deleteAllValue1(Integer id) {
	//MobileEntity m=mr.findById(id).get();
	mr.deleteById(id);
	return "Deleted successfully";
}



public List<MobileEntity> getMaximum(Integer a,Integer b) {
	return mr.getMaximum(a,b);
}




public Integer getMaxi() {
	return mr.getMaxi();
}



public Integer getSingleMax(Integer a) {
	return mr.getSinglemax(a);
}






public List<String> getjpql(Integer a) {
	return mr.getjpql(a);
}



public List<MobileEntity> getExcept(String a) {
	return mr.getExcept(a);
}



public List<MobileEntity> getExceptprice(Integer b) {
	return mr.getExceptprice(b);
}







public List<MobileEntity> getExceptcolor(String b) {
	// TODO Auto-generated method stub
	return mr.getExceptcolor(b);
}




}
		
	

