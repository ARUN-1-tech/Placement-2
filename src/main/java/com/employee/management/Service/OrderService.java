package com.employee.management.Service;

import com.employee.management.Models.CartItem;
import com.employee.management.Models.Student;
import com.employee.management.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final StudentRepository studentRepository;

    public Optional<OrderResponse> createOrder(String sutdentID){
        List<CartItem> cartItem=cartService.getCart(sutdentID);
        if(cartItem.isEmpty()) {
            return Optional.empty();
        }
        Optional<Student> studentOptional=studentRepository.findBy(Long.valueOf(studentID));
        if(studentOptional.isEmpty()) {
            return Optional.empty();
        }
        Student student=studentOptional.get();
        BigDecimal
    }
}
