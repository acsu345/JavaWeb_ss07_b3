package org.example.session07.bai03.service;

import org.example.session07.bai03.model.Category;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class CategoryService {

    public List<Category> findAll() {
        return Arrays.asList(
                new Category(1, "Khai vị"),
                new Category(2, "Món chính"),
                new Category(3, "Đồ uống"),
                new Category(4, "Tráng miệng")
        );
    }
}