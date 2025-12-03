package com.example.InstagramClone.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.InstagramClone.modal.Story;

@Repository
public interface StoryRepo extends JpaRepository<Story, Long>{

	@Query("SELECT s FROM Story s WHERE s.user.userId= :userId")
	List<Story> findAllStoryByUserId(@Param("userId") Integer userId);
}
