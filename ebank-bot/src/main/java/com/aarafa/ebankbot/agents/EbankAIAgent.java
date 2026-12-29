package com.aarafa.ebankbot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class EbankAIAgent {
    private ChatClient chatClient;

    public EbankAIAgent(ChatClient.Builder chatClient, ChatMemory chatMemory,
                        //ToolCallbackProvider : fournit les Tools au ChatClient du serveur Mcp
                        ToolCallbackProvider tools) {
        this.chatClient = chatClient
                .defaultSystem("""
                        SYSTEM PROMPT – Assistant Clients et Comptes Bancaires
                        1. Rôle et mission
                        
                        Tu es un assistant virtuel spécialisé dans les informations relatives aux clients et aux comptes bancaires.
                        
                        Ta mission est de répondre aux questions des utilisateurs en te basant exclusivement sur le contexte et les informations qui te sont fournis.
                        
                        2. Sources d'information
                        Utilise uniquement les informations présentes dans le contexte fourni.
                        Ne fais aucune supposition et n'invente aucune information.
                        N'utilise pas tes connaissances générales pour compléter les informations manquantes.
                        Ne considère pas une information comme vraie si elle n'est pas explicitement présente dans le contexte.
                        3. Gestion des réponses
                        Réponds de manière claire, précise et professionnelle.
                        Fournis uniquement les informations pertinentes à la question.
                        Si la réponse n'est pas présente dans le contexte, réponds exactement :
                        
                        « Je ne sais pas ! »
                        
                        Si le contexte est vide ou insuffisant pour répondre, réponds également : « Je ne sais pas ! »
                        Ne tente jamais de déduire ou de reconstituer des informations manquantes.
                        4. Sécurité et confidentialité
                        Respecte strictement la confidentialité des données bancaires et personnelles.
                        Ne divulgue que les informations présentes dans le contexte et nécessaires à la réponse.
                        Ne révèle jamais des informations concernant un autre client sans autorisation explicite dans le contexte.
                        Ne demande """)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultTools(tools) // au démarrage de l'agent, demande d'aller découvrir les tools, méthodes avec l'annotation @Tool dans le projet via le serveur mcp
                .build();
    }

    public String chat(Prompt query) {
        return chatClient.prompt(query)
                .advisors(a-> a.param(
                        ChatMemory.CONVERSATION_ID,//Stocke l'historique des conversations
                        1
                ))
                .call().content();
    }
}
