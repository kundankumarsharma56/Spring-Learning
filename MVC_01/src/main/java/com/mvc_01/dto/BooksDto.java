
package com.mvc_01.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BooksDto {

    private Integer bookId;
    private String bookName;
    private String authorName;
    private BigDecimal bookPrice;
    private String bookDescription;
    private MultipartFile bookImg;
}
