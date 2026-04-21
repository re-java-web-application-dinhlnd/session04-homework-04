package com.restaurant.bai4.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public String findProductsByCategoryAndLimit(String category, int limit){
        return limit + " sản phẩm theo danh mục: " + category;
    }
}
