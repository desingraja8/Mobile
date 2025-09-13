package com.Mobiles.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Mobiles.Entity.MobileEntity;

public interface MobileRepository extends JpaRepository<MobileEntity,Integer> {

@Query(value="Select *From mobile_table where price between ?1 and ?2",nativeQuery=true) 
public List<MobileEntity> getMaximum(Integer a,Integer b);

	
	
	
	
@Query(value="select max(price) from mobile_table",nativeQuery=true)
public Integer getMaxi();



@Query(value="select * from mobile_table where price=?1",nativeQuery=true)
public Integer getSinglemax(Integer a);
         

@Query(value="select e.brand from MobileEntity e where e.price=?1")
public List<String> getjpql(Integer a);




@Query(value="select e from MobileEntity e where e.brand=?1")
public List<MobileEntity> getExcept(String a);




@Query(value="select e from MobileEntity e where e.price=?1 ")
public List<MobileEntity> getExceptprice(Integer a);




@Query(value="select e from MobileEntity e where e.color=?1 ")
public List<MobileEntity> getExceptcolor(String b);


}
