package com.example.InstagramClone.dto;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
@Component
public class PostDto {

	private String caption;
	
	private String img;
	
	private String location;
	
	private UserDto user;

	@Override
	public String toString() {
		return "PostDto [caption=" + caption + ", img=" + img + "]";
	}

	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}

	public String getImg() {
		return img;
	}

	public void setImg(String img) {
		this.img = img;
	}
	
	public PostDto() {
		
	}
	
}
