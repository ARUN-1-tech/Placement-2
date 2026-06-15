package com.employee.management.Repository;

import com.employee.management.Models.CartItem;
import com.employee.management.Models.Product;
import com.employee.management.Models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<CartItem,Long> {
    CartItem deleteByStudentIdAndProductId(Student student, Product product);
    CartItem findByStudentAndProduct(Student student, Product product);
    List<CartItem> findByStudent(Student student);
}
