package com.springai.springaifirstproject.Order;

import com.springai.springaifirstproject.PromptConfig.PromptConfig;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Optional;

@Controller
public class OrderController {

    private final ChatClient chatClient;
    private final OrderRepository orderRepository;

    public OrderController(ChatClient.Builder builder,
                           OrderRepository orderRepository) {
        this.chatClient = builder.build();
        this.orderRepository = orderRepository;
    }

    @GetMapping("/order")
    @ResponseBody
    public String orderAssistant(@RequestParam String orderId,
                                 @RequestParam String question) {

        Optional<OrderEntity> optionalOrder =
                orderRepository.findById(orderId);

        String context;
        String systemPrompt= """
                You are an e-commerce customer support assistant.
                Use the following information to answer the customer's question.
                """;

        if (optionalOrder.isPresent()) {

            OrderEntity order = optionalOrder.get();

            context = """
                    Customer Name: %s
                    Order ID: %s
                    Product: %s
                    Order Status: %s
                    Expected Delivery: %s
                    """.formatted(
                    order.getCustomer_name(),
                    order.getOrder_id(),
                    order.getProduct_name(),
                    order.getOrder_status(),
                    order.getExpected_delivery()
            );

        } else {

            context = """
                    No order record was found for Order ID: %s.
                    The order information is unavailable.
                    """.formatted(orderId);
        }

        String prompt = """
                

                Order Information:
                %s

                Customer Question:
                %s

                IMPORTANT:
                If the order information is unavailable, clearly inform the customer that you cannot
                provide the requested information. Never invent order details.
                """.formatted(context, question);

        return chatClient.prompt()
                .system(PromptConfig.CUSTOMER_SUPPORT)
                .user(prompt)
                .call()
                .content();
    }
}
