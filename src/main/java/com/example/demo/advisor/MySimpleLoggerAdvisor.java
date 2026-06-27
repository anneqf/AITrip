package com.example.demo.advisor;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisor;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisorChain;

import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
public class MySimpleLoggerAdvisor implements CallAdvisor, StreamAdvisor {
    @Override
    public ChatClientResponse adviseCall(ChatClientRequest request, CallAdvisorChain chain) {
        System.out.println("[MySimpleLoggerAdvisor] 请求前：" + request);
        ChatClientResponse response = chain.nextCall(request);
        System.out.println("[MySimpleLoggerAdvisor] 响应后：" + response);
        return response;
    }

    @Override
    public Flux<ChatClientResponse> adviseStream(ChatClientRequest request, StreamAdvisorChain chain) {
        System.out.println("[MySimpleLoggerAdvisor] 响应流开始：" + request);
        return chain.nextStream(request)
                .doOnNext(response -> System.out.println("[MySimpleLoggerAdvisor]收到的响应流片段：" + response));
    }

    @Override
    public String getName() {
        return "简单日志Advisor";
    }

    // ... existing code ...



    /**
     * 获取此Advisor的执行顺序优先级
     *
     * <p>返回值越小，优先级越高，越先执行。
     * 返回0表示使用默认优先级。</p>
     *
     * @return 执行顺序值，数值越小优先级越高
     */
    @Override
    public int getOrder() {
        return 0;
    }


}
