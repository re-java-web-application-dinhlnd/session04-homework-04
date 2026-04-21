package com.restaurant.bai4.controller;

import com.restaurant.bai4.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

@Controller("legacyControllerBai4")
@RequestMapping("/bai4")
public class LegacyController {
    private OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService) {
        this.orderService = orderService;
    }

    /*
    - Em xóa các phương thức khác vì để tránh loạn các code bài cũ.
    - File ảnh yêu cầu trong đề bài em để ở thư mục assets ạ

    - Bản thiết kế luồng I/O:
    Dữ liệu vào từ URL (/bai4/products?category=chay&limit=10) 
    -> Controller (bắt qua @RequestParam) 
    -> Đẩy vào ModelMap (keys: category, limit, message, productList) 
    -> File View (product-list.jsp)

    -> nếu cố tình gõ sai URL (?category=chay&limit=abc) sẽ có lỗi 400
    -> cụ thể lỗi MethodArgumentTypeMismatchException
    -> cách giải quyết lỗi này là dùng @ExceptionHandler
    */

    @GetMapping("/products")
    public String showProducts(
            @RequestParam(value = "category", required = false, defaultValue = "all") String category,
            @RequestParam(value = "limit", required = false, defaultValue = "0") int limit,
            ModelMap modelMap
    ) {

        modelMap.addAttribute("productList", orderService.getProductsByCategoryAndLimit(category, limit))
                .addAttribute("category", category)
                .addAttribute("limit", limit)
                .addAttribute("message", "Tìm kiếm thành công!");

        return "product-list";
    }
}

