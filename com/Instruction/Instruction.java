package com.instruction;
import com.runtime.Environment;

public interface Instruction {
	public void execute(Environment env);
}