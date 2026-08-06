package com.Project.BookManagement.service;

import com.Project.BookManagement.dto.BookRequestDTO;
import com.Project.BookManagement.dto.BookResponseDTO;
import com.Project.BookManagement.entity.Book;
import com.Project.BookManagement.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    // CREATE
    public BookResponseDTO createBook(BookRequestDTO dto) {
        Book book = Book.builder()
                .title(dto.title())
                .author(dto.author())
                .build();

        Book savedBook = bookRepository.save(book);
        return mapToResponse(savedBook);
    }

    // READ ALL
    public List<BookResponseDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // READ ONE
    public BookResponseDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with ID: " + id));
        return mapToResponse(book);
    }

    // UPDATE
    public BookResponseDTO updateBook(Long id, BookRequestDTO dto) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with ID: " + id));

        existingBook.setTitle(dto.title());
        existingBook.setAuthor(dto.author());

        Book updatedBook = bookRepository.save(existingBook);
        return mapToResponse(updatedBook);
    }

    // DELETE
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found with ID: " + id);
        }
        bookRepository.deleteById(id);
    }

    // Helper method to convert Entity models into clean Response DTOs
    private BookResponseDTO mapToResponse(Book book) {
        return new BookResponseDTO(
                book.getId(),
                book.getTitle(),
                book.getAuthor()
        );
    }
}
