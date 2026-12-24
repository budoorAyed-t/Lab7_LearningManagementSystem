package com.example.demo.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Source {
    @NotEmpty(message = "Source type cannot be empty.")
    @Pattern(regexp = "((?i)video(?-i))|((?i)book(?-i))|((?i)audio(?-i))|((?i)scientific paper(?-i))|((?i)lecture(?-i))",
            message = "There are only five available sources: book, scientific paper, lecture, video, and audio.")
    private String type;
    @NotEmpty(message = "Source URL cannot be empty.")
    @NotBlank(message = "URL cannot contain a blank space.")
    private String url;
}
