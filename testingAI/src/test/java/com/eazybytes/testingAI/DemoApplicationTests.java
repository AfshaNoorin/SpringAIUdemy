package com.eazybytes.testingAI;

import com.eazybytes.testingAI.controller.ChatController;
import org.junit.jupiter.api.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.evaluation.FactCheckingEvaluator;
import org.springframework.ai.chat.evaluation.RelevancyEvaluator;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.document.Document;
import org.springframework.ai.evaluation.EvaluationRequest;
import org.springframework.ai.evaluation.EvaluationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;
import org.springframework.test.context.TestPropertySource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestPropertySource(properties = {"spring.ai.openai.api-key=${OPENAI_API_KEY}",
        "logging.level.org.springframework.ai.chat.client.advisor=DEBUG"})
class DemoApplicationTests {

    @Autowired
    private ChatController chatController;

    @Autowired
    private ChatModel chatModel;

    private ChatClient chatClient;

    private RelevancyEvaluator relevancyEvaluator;

    private FactCheckingEvaluator factCheckingEvaluator;

    @Value("${test_relevancy.min-score:0.7}")
    private float minimumRelevancyscore;

    @Value("classpath:/promptTemplates/systemPromptTemplate.st")
    private Resource promptTemplate;

    @BeforeEach
    void setUp() {

        ChatClient.Builder chatClientBuilder=ChatClient.builder(chatModel).defaultAdvisors
                (new SimpleLoggerAdvisor());
        this.chatClient = chatClientBuilder.build();
        this.relevancyEvaluator=new RelevancyEvaluator(chatClientBuilder);
        this.factCheckingEvaluator=new FactCheckingEvaluator(chatClientBuilder);
    }

	@Test
    @DisplayName("Should return relevant response for basic geography question")
    @Timeout(value = 30)
	void evaluateRelevancyForGeographyQuestion() {

        String question="what is the capital of India?";

        String aiResponse=chatController.chat(question);
        EvaluationRequest evaluationRequest=new EvaluationRequest(question,aiResponse);
        EvaluationResponse evaluationResponse=this.relevancyEvaluator.evaluate(evaluationRequest);

        Assertions.assertAll(()->assertThat(aiResponse).isNotBlank(),()->assertThat(evaluationResponse.isPass())
                .withFailMessage("""
                        ===========================
                        The answer was not consider relevant 
                        question : %s
                        evaluationResponse : %s
                        ===========================
                        """,question,evaluationResponse).isTrue(),()->assertThat(evaluationResponse.getScore())
                .withFailMessage("""
                        ===========================
                        The score %.2f is lower than the minimum required  %.2f.
                        Question : "%s"
                        EvaluationResponse : "%s"
                        ===========================
                        """,evaluationResponse.getScore(),minimumRelevancyscore,question,aiResponse).isGreaterThan(minimumRelevancyscore));


	}

    @Test
    @DisplayName("Should return factually correct responses for gravity-related question")
    @Timeout(value = 30)
    void evaluateFactAccuracyForGravityQuestion() {

        String question="who discovered the law of universal gravitation?";

        String aiResponse=chatController.chat(question);
        EvaluationRequest evaluationRequest=new EvaluationRequest(question,aiResponse);
        EvaluationResponse evaluationResponse=factCheckingEvaluator.evaluate(evaluationRequest);

        Assertions.assertAll(()->assertThat(aiResponse).isNotBlank(),()->assertThat(evaluationResponse.isPass())
                .withFailMessage("""
                        ===========================
                        The answer was not factually correct
                        question : %s
                        evaluationResponse : %s
                        ===========================
                        """,question,evaluationResponse).isTrue());



    }
    @Test
    @DisplayName("Should correctly evaluate factual correct response based on HR Policy context RAG scenario")
    @Timeout(value = 30)
    void evaluateHrPolicyAnsweringWithRagContext() throws IOException {

        String question="How many paid leaves do employees get annually?";

        String aiResponse=chatController.promptStuffing(question);

        String retrivedContext=promptTemplate.getContentAsString(StandardCharsets.UTF_8);

        EvaluationRequest evaluationRequest=new EvaluationRequest(question, List.of(new Document(retrivedContext)),aiResponse);
        EvaluationResponse evaluationResponse=factCheckingEvaluator.evaluate(evaluationRequest);

        Assertions.assertAll(()->assertThat(aiResponse).isNotBlank(),()->assertThat(evaluationResponse.isPass())
                .withFailMessage("""
                        ===========================
                        The answer was not factually correct
                        question : %s
                        evaluationResponse : %s
                        ===========================
                        """,question,evaluationResponse).isTrue());



    }
}
