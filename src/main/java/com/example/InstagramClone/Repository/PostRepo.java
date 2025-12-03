package com.example.InstagramClone.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.InstagramClone.dto.UserDto;
import com.example.InstagramClone.modal.UsersPost;

@Repository
public interface PostRepo extends JpaRepository<UsersPost, Long> {
	
	@Query("SELECT p FROM UsersPost p WHERE p.user.userId = :userId")
	List<UsersPost> findByUser_UserId(Integer userId);
	@Query("SELECT p FROM UsersPost p WHERE p.user.userId IN :userIds ORDER BY p.createdAt DESC")
	List<UsersPost> findAllPostsByUserIds(@Param("userIds") List<Integer> userIds);	
}
