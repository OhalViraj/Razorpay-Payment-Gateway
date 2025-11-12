package com.razorpayapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.razorpayapp.dto.StudentOrder;

public interface StudentOrderRepo extends JpaRepository<StudentOrder, Integer>{

	public StudentOrder findByRazorpayOrderId(String orderId);
}
