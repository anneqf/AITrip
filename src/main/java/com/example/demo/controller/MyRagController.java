package com.example.demo.controller;

import com.example.demo.util.DocumentParseUtil;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rag")
public class MyRagController {

    @Autowired
    private DocumentParseUtil documentParseUtil;
    @Autowired
    private TokenTextSplitter tokenTextSplitter;
    @Autowired
    private VectorStore vectorStore;
    @Autowired
    private ChatClient chatClient2;

    @RequestMapping("/chat")
    public String chat(@RequestParam String question){
        QuestionAnswerAdvisor questionAnswerAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(SearchRequest.builder()
                        .similarityThreshold(0.7).build()
                ).build();
        return chatClient2.prompt().user(question)
                .advisors(questionAnswerAdvisor)
                .call().content();
    }


    @RequestMapping("/addDocs")
    public String addDocs(){
        List<Document> documentList = documentParseUtil.parse("E:\\jave\\Spring_ai\\_\\upload\\password.txt");
        //切割文档
        List<Document> chunks = tokenTextSplitter.split(documentList);
        //添加到向量库
        vectorStore.add(chunks);
        System.out.println("向量存储成功，共"+chunks.size()+"块");

        return "ok";
    }

    //rag相似度查询
    @RequestMapping("/search")
    public String search(){
        List<Document> docs = vectorStore.similaritySearch(
              SearchRequest.builder().
                        query("密码是什么")
                                .similarityThreshold(0.7)
                      .build()
        );
        for (Document doc : docs) {
            System.out.println("内容: " + doc.getText());
            System.out.println("相似度: " + doc.getScore());
            System.out.println("---");
        }
        return "ok";
    }
}
