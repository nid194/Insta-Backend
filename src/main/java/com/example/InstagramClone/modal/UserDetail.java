package com.example.InstagramClone.modal;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.example.InstagramClone.dto.UserDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "userdetails")
@NoArgsConstructor
public class UserDetail {

		@Id
		@GeneratedValue(strategy =  GenerationType.IDENTITY)
		@Column(name = "user_id")
		private int userId;
		@Column(name = "username", unique = true)
		@JsonProperty("username")
		private String userName;
		@Column(name = "name")
		private String name;
		@Column(name = "profile_img", length = 1000)
		private String profileImg;
		@Column(name = "email", unique = true)
		private String email;
		@Column(name = "password")
		private String password;
		private String bio;
		private String gender;
		
		@Embedded
		@ElementCollection
		@CollectionTable(name = "user_followers", joinColumns = @JoinColumn(name = "users_id"))
		@AttributeOverrides({
		    @AttributeOverride(name = "userId", column = @Column(name = "follower_id")),
		    @AttributeOverride(name = "email", column = @Column(name = "follower_email"))
		})
		private Set<UserDto> follower= new HashSet<>(); 	
		
		@Embedded
	    @ElementCollection
	    @CollectionTable(name = "user_following", joinColumns = @JoinColumn(name = "users_id"))
		@AttributeOverrides({
		    @AttributeOverride(name = "userId", column = @Column(name = "following_id")),
		    @AttributeOverride(name = "email", column = @Column(name = "following_email"))
		})
		private Set<UserDto> following = new HashSet<>();
		
		@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
		private List<Story> story = new ArrayList<>();	
		
		@ManyToMany
		@JoinTable(
			    name = "user_saved_posts",
			    joinColumns = @JoinColumn(name = "user_id"),
			    inverseJoinColumns = @JoinColumn(name = "post_id")
			)
		private List<UsersPost> savedPost = new ArrayList<>();
		
		@ManyToMany
		@JoinTable(
			    name = "user_reel",
			    joinColumns = @JoinColumn(name = "user_id"),
			    inverseJoinColumns = @JoinColumn(name = "reel_id")
			)
		private List<Reel> savedReel = new ArrayList<>();
		
		public String getBio() {
			return bio;
		}
		public void setBio(String bio) {
			this.bio = bio;
		}
		public Set<UserDto> getFollower() {
			return follower;
		}
		public void setFollower(Set<UserDto> follower) {
			this.follower = follower;
		}
		public Set<UserDto> getFollowing() {
			return following;
		}
		public void setFollowing(Set<UserDto> following) {
			this.following = following;
		}
		public List<Story> getStory() {
			return story;
		}
		public void setStory(List<Story> story) {
			this.story = story;
		}
		public List<UsersPost> getSavedPost() {
			return savedPost;
		}
		public void setSavedPost(List<UsersPost> savedPost) {
			this.savedPost = savedPost;
		}
		public int getUserId() {
			return userId;
		}
		public void setUserId(int userId) {
			this.userId = userId;
		}
		public String getUserName() {
			return userName;
		}
		public void setUserName(String userName) {
			this.userName = userName;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getProfileImg() {
			return profileImg;
		}
		public void setProfileImg(String profileImg) {
			this.profileImg = profileImg;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getGender() {
			return gender;
		}
		public void setGender(String gender) {
			this.gender = gender;
		}
		public List<Reel> getSavedReel() {
			return savedReel;
		}
		public void setSavedReel(List<Reel>savedReel) {
			this.savedReel = savedReel;
		}
		
		public UserDetail(int userId, String userName, String name, String profileImg, String email, String password,
				String bio, Set<UserDto> follower, Set<UserDto> following, List<Story> story,
				List<UsersPost> savedPost, String gender,List<Reel> savedReel) {
			super();
			this.userId = userId;
			this.userName = userName;
			this.name = name;
			this.profileImg = profileImg;
			this.email = email;
			this.password = password;
			this.bio = bio;
			this.follower = follower;
			this.following = following;
			this.story = story;
			this.savedPost = savedPost;
			this.gender = gender;
			this.savedReel = savedReel;
		}
		
		@Override
		public String toString() {
			return "UserDetail [userId=" + userId + ", userName=" + userName + ", name=" + name + ", profileImg="
					+ profileImg + ", email=" + email + ", bio=" + bio + ", follower="
					+ follower + ", following=" + following + ", story=" + story + ", savedPost=" + savedPost + ", gender=" + gender + ", reelofUser=" + savedReel + "]";
		}
		
		
	    
}
