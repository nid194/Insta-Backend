package com.example.InstagramClone.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.InstagramClone.modal.Reel;
import com.example.InstagramClone.modal.UserDetail;
import com.example.InstagramClone.modal.UsersPost;

@Repository
public interface ReelRepo extends JpaRepository<Reel, Long>{

	List<Reel> findReelsByOrderByCreatedAtDesc();
	
	List<Reel> findByUser_UserId(int userId);
	
	@Query("SELECT r FROM Reel r WHERE r.user.userId IN :userIds ORDER BY r.createdAt DESC")
	List<Reel> findAllReelsByUserIds(@Param("userIds") List<Integer> userIds);	
}
