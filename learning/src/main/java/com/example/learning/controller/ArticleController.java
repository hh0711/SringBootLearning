package com.example.learning.controller;


import com.example.learning.pojo.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/article")
public class ArticleController {
    @GetMapping
    public Result<String> getArticle() {
        return Result.success("获取文章的数据成功");
    }
}
