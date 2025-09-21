package com.paravar.ai;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class ParavarTecMcpServerWebfluxApplication {

	public static void main(String[] args) {
		SpringApplication.run(ParavarTecMcpServerWebfluxApplication.class, args);
	}

	@Bean
	public List<ToolCallback> toolCallbacks(VideoTools videoTools) {
		return List.of(ToolCallbacks.from(videoTools));
	}

}
