package com.example.InstagramClone.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.InstagramClone.modal.UserDetail;

@Repository
public interface DetailRepo extends JpaRepository<UserDetail, Integer>{

	UserDetail findByEmail(String email);
	UserDetail findByUserName(String userName);
	List<UserDetail> findAllUsersByUserId(int userId);
	@Query("SELECT DISTINCT user From UserDetail user WHERE user.userName LIKE CONCAT('%', :query, '%') OR user.email LIKE CONCAT('%', :query, '%')")
	List<UserDetail> findByQuery(@Param("query") String query);
}
