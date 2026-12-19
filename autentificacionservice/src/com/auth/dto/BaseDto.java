package com.auth.dto;

import java.util.UUID;

import org.springframework.lang.Nullable;

import lombok.Data;

@Data
public class BaseDto {

	@Nullable
	private UUID id;

}
