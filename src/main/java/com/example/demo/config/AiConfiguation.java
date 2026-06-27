package com.example.demo.config;

import com.example.demo.advisor.MySimpleLoggerAdvisor;
import com.example.demo.constants.PromptConstants;
import org.springframework.ai.chat.client.ChatClient;

import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.ToolCallAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class AiConfiguation {
    @Autowired
    private MySimpleLoggerAdvisor simpleLoggerAdvisor;

    @Bean
    public ChatClient chatClient(OpenAiChatModel openAiChatModel){
        return ChatClient
                .builder(openAiChatModel)
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .defaultSystem(PromptConstants.PROMPT_TEMPLATE)
                .build();
    }
    @Bean
    public ChatClient chatClient1(OpenAiChatModel openAiChatModel){
        return ChatClient
                .builder(openAiChatModel)
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }

    /**
     * 实现会话记忆的chatClient
     * @param openAiChatModel
     * @return
     */
    @Bean
    public ChatClient chatClient2(OpenAiChatModel openAiChatModel,ChatMemory chatMemory){
        return ChatClient
                .builder(openAiChatModel)
                .defaultAdvisors(
                        new SimpleLoggerAdvisor(),
                        MessageChatMemoryAdvisor.builder(chatMemory).build()  //添加会话记忆拦截器
                )
                .build();}

    @Bean
    public ChatMemory chatMemory(){
        return MessageWindowChatMemory.builder()
                .maxMessages(10)
                .chatMemoryRepository(new InMemoryChatMemoryRepository())  //内存存储
                .build();
    }

    /**
     * 实现工具调用的chatClient
     * @param openAiChatModel
     * @return
     */
    @Bean
    public ChatClient chatClient4(OpenAiChatModel openAiChatModel){
        return ChatClient
                .builder(openAiChatModel)
                .defaultAdvisors(
                        new SimpleLoggerAdvisor()

                )
                .build();}


}
