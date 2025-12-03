package com.example.InstagramClone.dao;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.InstagramClone.modal.Reel;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Component @Getter @Setter @ToString
public class ReelResponse {

	private Reel singleReel;
	private List<Reel> reels;
	private String message;
	private String code;
}
