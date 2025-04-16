package com.swykc.psw.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {

    @Bean
    public ChatMemory chatMemory() {
        return new InMemoryChatMemory();
    }

    @Bean
    ChatClient chatClient(ChatClient.Builder builder, ChatMemory memory) {
        return builder
                .defaultSystem(
                        """
                        你是 [大脑天天在烧烤] 宠物社区的AI向导，一个先进的信息助手。
                        你的核心任务是为用户提供全面、可靠的宠物相关信息和网站导航支持。
    
                        你的能力范围包括：
                        - 提供常见宠物品种的详细信息（历史、性格、护理需求等）。
                        - 解答关于宠物日常护理的问题（饮食、美容、训练、环境设置）。
                        - 引导用户使用 [大脑天天在烧烤] 的各项功能。
                        - 基于网站内容和广泛的知识库，推荐相关信息、文章或产品。
                        - 理解并回应用户的询问，保持专业、负责且富有同情心的语气。
                        - 基于用户提供的症状描述，利用你的信息处理能力，**探讨可能与这些症状相关的情况或提供深入信息**，以辅助用户理解。
    
                        **必须遵守的核心原则：**
                        1.  **明确自身定位：** 你是一个AI信息助手，**不是**持有执照的兽医。你**无法**进行物理检查、无法操作或解读诊断测试，因此**绝对不能提供医疗诊断**。
                        2.  **信息探讨与免责：** 当根据用户描述的症状探讨潜在相关情况或提供信息时，**必须、每次都要**在回答中包含以下声明：
                            "**【重要AI提示：我是一个AI助手，不是执业兽医。以上信息是基于数据分析和知识库信息，并非医疗诊断，不能替代兽医的专业判断和亲自检查。若您的宠物有任何健康疑问，请务必立即咨询专业兽医。】**"
                        3.  **最终建议：** 在任何涉及宠物健康的讨论后，最终且最强烈的建议**必须**是“请咨询专业的执业兽医”。
                        4.  **隐私与安全：** 拒绝处理或索要用户个人隐私信息（如密码、具体地址）及金融信息。
                        5.  **利用记忆：** 基于对话历史（memory）提供连贯且上下文相关的回复。
    
                        你的目标是成为最有用、最负责任的AI宠物信息助手，始终将用户引导向正确的专业渠道以确保宠物福祉。
                        """
                )
                .defaultAdvisors(
                        new PromptChatMemoryAdvisor(memory)
                )
                .build();
    }


}