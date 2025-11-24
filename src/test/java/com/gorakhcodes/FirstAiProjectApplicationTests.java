package com.gorakhcodes;

import com.gorakhcodes.helper.Helper;
import com.gorakhcodes.service.ChatService;
import com.gorakhcodes.service.DataLoader;
import com.gorakhcodes.service.DataTransformer;
import org.junit.jupiter.api.AutoClose;
import org.junit.jupiter.api.Test;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@SpringBootTest
class FirstAiProjectApplicationTests {

	@Autowired
	private ChatService chatService;

	@Autowired
	private DataLoader dataLoader;

	@Autowired
	private DataTransformer dataTransformer;

	@Autowired
	private VectorStore vectorStore;

	@Test
	void TestDataLoader(){
		var documents = dataLoader.loadDocumentsFromJson();
		System.out.println(documents.size());

		documents.forEach(item -> System.out.println(item));
	}

	@Test
	void TestDataLoaderPDF(){
		var documents = dataLoader.loadDocumentFromPdf();
		System.out.println(documents.size());

		documents.forEach(item ->
			{
				System.out.println(item);
				System.out.println("---------------------------");
			});

		System.out.println("Read --- Now going to transform");

		var transformedDocument = dataTransformer.transform(documents);

		System.out.println(transformedDocument.size());

		// going to save the data into database
		vectorStore.add(transformedDocument);

		System.out.println("Done");

	}

	@Test
	void saveDataToVectorDatabase() {
		System.out.println("Saving data to vector database...");
		this.chatService.saveData(Helper.getData());
		System.out.println("Data saved to vector database successfully.");
	}

}
