package re.b1_ss8.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import re.b1_ss8.model.dto.ShippingLabelDTO;

/**
 * Nguyên nhân: Thiếu Validation ở tầng DTO và thiếu bộ xử lý ngoại lệ tập trung (Global Exception Handler).
 * Cơ chế: * Hacker dùng Postman có thể gửi dữ liệu sai cấu trúc hoặc thiếu trường.
 *
 * Vì DTO không có ràng buộc, các trường này có thể bị null. Khi code xử lý tiếp theo (Service/DB)
 * thực hiện các hàm trên giá trị null mà không kiểm tra, nó sẽ gây ra NullPointerException.
 *
 * Thay vì trả về lỗi 400 (Bad Request) một cách chủ động, Server gặp sự cố bất ngờ và tự động quăng
 * lỗi 500 Internal Server Error mặc định.
 */

@Controller
@RequestMapping("/shipping")
public class ShippingController {
   @GetMapping("/add")
   public String addShipping(Model model){
      model.addAttribute("shipping", new ShippingLabelDTO());
      return "shipping_add";
   }

   @PostMapping("/add")
   public String addShipping(@Valid @ModelAttribute("shipping") ShippingLabelDTO shippingLabelDTO, BindingResult bindingResult, Model model){
      if (bindingResult.hasErrors()){
         model.addAttribute("error","Form có lỗi");
         return "shipping_add";
      }
      return "shipping_list";
   }
}
