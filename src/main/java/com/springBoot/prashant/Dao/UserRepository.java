package com.springBoot.prashant.Dao;

import com.springBoot.prashant.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface  UserRepository extends CrudRepository<User,Integer>{

    // custom finder method/Derived Query Method
    // Go and check keyword from JPA Query Methods On https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
// note : always use camel case for custom finder method and always start with "findBy" than that column name
//    public List<User> findByName(String name);
//    public List<User> findByNameAndCity(String name, String city);
//    public List<User> findByIdLessThan(int Id);


    // @Query annotation use for take output from DB via Query (i.e : JPQL and Native/SQL Query )
    // @param annotation use for send parameter to query via method/spring boot.
    // use this Query method if you need to write big Query and for those queries which is not possible from JPA Query methods than use this.
//    @Query(nativeQuery = true,value = "Select * from Spring_test.user Where name=:n")
//    public List<User> selectByUser(@Param("n") String name );

    //with multiple params and or operator use
    @Query(nativeQuery = true ,value ="Select * from user where name=:n and city=:c")
    public List<User> selectByUserAndCity(@Param("n") String name,@Param("c") String city);



}
