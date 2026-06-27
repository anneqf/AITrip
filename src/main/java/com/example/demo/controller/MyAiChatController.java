package com.example.demo.controller;

import com.example.demo.entity.BookReview;
import com.example.demo.entity.TopicBook;
import com.example.demo.tools.DateTimeTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import java.util.List;
import java.util.Map;

@RestController
public class MyAiChatController {

    @Autowired
    private ChatClient chatClient1;

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private ChatClient chatClient2;

    @Autowired
    private ChatClient chatClient4;
    @Autowired
    private DateTimeTools dateTimeTools;
    @GetMapping("/ai")
    public String chat(@RequestParam("question") String question){
        return chatClient.prompt()//创建Prompt对象，用于构建聊天请求
                .user(question)//设置用户输入
                .call()//调用大模型，获取响应
                .content();//获取响应内容
    }
    @GetMapping(value = "/ai2",produces = "text/html;charset=UTF-8")
    public Flux<String> chatFlux(@RequestParam("question") String question){
        return chatClient.prompt()//创建Prompt对象，用于构建聊天请求
                .user(question)//设置用户输入
                .stream().content();
    }
    @GetMapping(value = "/ask",produces = "text/html;charset=UTF-8")
    public Flux<String> ask(@RequestParam("question") String topic){
        PromptTemplate template = PromptTemplate.builder()
                .template("介绍一下{topic}")
                .build();

        Prompt prompt = template.create(Map.of("topic",topic));

        return chatClient
                .prompt(prompt)
                .stream().content();

    }

    @GetMapping(value = "/ask2",produces = "text/html;charset=UTF-8")
    public Flux<String> ask2(@RequestParam("question") String topic){
       return chatClient.prompt()
               .system("你是一个专业的书评助手")
               .user(u->u.text("请写一个关于{topic}的书评").param("topic",topic))
                .stream().content();
    }



    @GetMapping(value = "/ask3")
    public String ask3(@RequestParam("question") String topic){

        TopicBook topicBook = chatClient1
                .prompt()
                .user(u->u.text("请写三个关于{topic}的书籍，只需返回书名").param("topic",topic))
                .system("你是一个专业的书评助手")
                .call()
                .entity(TopicBook.class);
        System.out.println(topicBook);
        return topicBook.getBooks().toString();
    }
    //结构化输出
  @GetMapping(value = "/ask4")
    public String ask4(@RequestParam("bookName") String book){
        List<BookReview> bookReviews = chatClient1
                .prompt()
                .user(u->u.text("请写三条关于{book}的评价信息").param("book",book))
                .system("你是一个专业的书评助手")
                .call()
                .entity(new ParameterizedTypeReference<>() {

                });
      System.out.println(bookReviews);
      return "ok";
    }

    @GetMapping("/ai/memory")
    public String chatWithMemory(@RequestParam("question") String question){
        return chatClient2.prompt()//创建Prompt对象，用于构建聊天请求
                .user(question)//设置用户输入
                .call()//调用大模型，获取响应
                .content();//获取响应内容
    }
    //区分聊天会话，用户对话隔离
    @GetMapping("/ai/memory/conversation")
    public String chatWithMemory(@RequestParam("question") String question,@RequestParam(value = "conversationId") String convId){
        return chatClient2.prompt()//创建Prompt对象，用于构建聊天请求
                .user(question)//设置用户输入
                .advisors(a->a.param(ChatMemory.CONVERSATION_ID,convId))
                .call()//调用大模型，获取响应
                .content();//获取响应内容
    }

    //工具调用
    @GetMapping("/ai/tool")
    public String chatWithTool(@RequestParam("question") String question){
        return chatClient4.prompt()//创建Prompt对象，用于构建聊天请求
                .user(question)//设置用户输入
                .tools(dateTimeTools)   //注册工具
                .call()//调用大模型，获取响应
                .content();//获取响应内容
    }

}
