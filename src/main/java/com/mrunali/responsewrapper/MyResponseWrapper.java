package com.mrunali.responsewrapper;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class MyResponseWrapper {

	private String message;
	private Object data;
	
}
