package com.example.InstagramClone.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.InstagramClone.modal.Comment;
import com.example.InstagramClone.modal.Reel;

@Repository
public interface CommentRepo extends JpaRepository<Comment, Long>{
	
	@Query("SELECT c FROM UsersPost u JOIN u.comments c WHERE u.postId = :postId")
    List<Comment> findCommentsByPostId(@Param("postId") Long postId);
	
	@Query("SELECT c FROM Reel r JOIN r.comments c WHERE r.reelId = :reelId")
	List<Comment> findCommentsByReelId(@Param("reelId") Long reelId);
}
