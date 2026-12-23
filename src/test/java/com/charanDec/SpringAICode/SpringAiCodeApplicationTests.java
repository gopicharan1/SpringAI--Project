package com.charanDec.SpringAICode;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
	"spring.ai.openai.api-key=test-key",
	"spring.ai.ollama.base-url=http://localhost:11434"
})
class SpringAiCodeApplicationTests {

	@Test
	void contextLoads() {
	}

}
