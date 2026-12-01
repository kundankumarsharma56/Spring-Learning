
package com.mvc_01.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "books_shelf")
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private Integer bookId;

    @Column(name = "books_name")
    private String bookName;

    @Column(name = "author_name")
    private String authorName;

    @Column(name = "book_price")
    private BigDecimal bookPrice;

    @Column(name = "book_description")
    private String bookDescription;

    @Lob
    @Column(name = "book_img", columnDefinition = "LONGBLOB")
    private byte[] bookImg;

    @Column(name = "book_img_content_type")
    private String bookImgContentType;
}
