package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class BookReview {
    String reviewerName;  //评价者
    int rating;  //评分
    String comment;  //评价内容
}
