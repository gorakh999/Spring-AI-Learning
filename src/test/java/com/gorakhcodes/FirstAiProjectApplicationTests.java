package com.gorakhcodes;

import com.gorakhcodes.helper.Helper;
import com.gorakhcodes.service.ChatService;
import org.junit.jupiter.api.AutoClose;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@SpringBootTest
class FirstAiProjectApplicationTests {

	@Autowired
	private ChatService chatService;

	@Test
	void saveDataToVectorDatabase() {
		System.out.println("Saving data to vector database...");
		this.chatService.saveData(Helper.getData());
		System.out.println("Data saved to vector database successfully.");
	}

}
