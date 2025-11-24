package com.ra.session10.service;
import com.ra.session10.model.entity.Customer;
import com.ra.session10.model.entity.Role;
import com.ra.session10.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Transactional(readOnly = true)
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Customer findById(Long id) {
        return customerRepository.findById(id);
    }

    @Transactional
    public boolean save(Customer customer) {
       return customerRepository.save(customer);
    }

    @Transactional
    public boolean update(long id ,Customer customer) {
        Customer oldCustomer = findById(id);
        if (oldCustomer == null) {
            return false;
        }else {
            return customerRepository.save(customer);
        }

    }

    @Transactional
    public String deleteById(long id) {
        Customer customer = findById(id);
        if(customer != null) {
            if(customer.getRole().toString().equals("ADMIN")){
                return "Không thể xóa admin !";
            }else {
                customerRepository.delete(customer);
                return "Xóa thành công khách hàng !" ;
            }
        }else {
           return "Khách hàng không tồn tại !" ;
        }
    }

    @Transactional
    public boolean checkEmailExist(String email) {
        return customerRepository.checkEmailExisted(email);
    }

    @Transactional
    public boolean checkUsernameExist(String username) {
        return customerRepository.checkUsernameExisted(username);
    }

    @Transactional
    public boolean checkPhoneExist(String phone) {
        return customerRepository.checkPhoneExisted(phone);
    }



}
