package com.example.demo.controller;

import org.springframework.ai.document.Document;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class MyEmController {

    @Autowired
    private OpenAiEmbeddingModel embeddingModel;
    @Autowired
    private VectorStore vectorStore;

    @RequestMapping("/addDoc")
    public String addDoc(){

        vectorStore.add(List.of(new Document("我爱学习Java"), new Document("Java的三大学习方法")
        ,new Document("我爱吃苹果")
        ));
        return "ok";
    }

    @RequestMapping("/search")
    public String search(){
        List<Document> docs = vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query("我爱学习Java")
                        .similarityThreshold(0.8)
                        .build()
        );
        for (Document doc : docs) {
            System.out.println("内容: " + doc.getText());
            System.out.println("相似度: " + doc.getScore());
            System.out.println("---");
        }
        return "ok";
    }

    @RequestMapping("/em")
    public String em() {
        float[] helloWorlds = embeddingModel.embed("hello world");
        System.out.println("得到的浮点数数组-->"+ Arrays.toString(helloWorlds));
        return "ok";
    }

}
