package com.springai.springaifirstproject.Book;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Optional;

@Controller
public class BookController {

    private final ChatClient chatClient;
    private final BookRepository bookRepository;

    public BookController(ChatClient chatClient, BookRepository bookRepository) {
        this.chatClient = chatClient;
        this.bookRepository = bookRepository;
    }

    @GetMapping("/book")
    @ResponseBody
    public String book(@RequestParam String bookId,@RequestParam String question){
        Optional<BookEntity> optionalBook = bookRepository.findById(bookId);

        String context;

        if (optionalBook.isPresent()){
            BookEntity book = optionalBook.get();

            context = """
                    Book name: %s
                    Book id: %s
                    Author name: %s
                    Book status: %s
                    """
                    .formatted(book.getBookName(),book.getBookId(),book.getAuthor(),book.getAvailability());
        }
        else {
            context = """
                    No book record was found for BookId: %s.
                    The book information is unavailable. 
                    """
                    .formatted(bookId);
        }

        String prompt = """
                You are librarian for customer support.
                Use the following information to answer customer's question.
                
                Book Information
                %s
                
                Customer Question
                %s
                
                OUTPUT CONSTRAINTS:
                
                Return ONLY a valid BSON Object.
                
                The BSON must contain excatly these fields:
                - bookName
                - author
                - availability
                
                If book information is unavailable:
                - bookName must be "UNKNOWN"
                - author must be "UNKNOWN"
                - availability must be "UNKNOWN"
                - messages must explain that the book was not found.
                
                Do not include Markdown Code Fences.
                Do not invent any information
                
                """.formatted(context,question);
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
