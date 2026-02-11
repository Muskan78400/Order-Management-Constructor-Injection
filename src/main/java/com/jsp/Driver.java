package com.jsp;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");

        Order order = (Order) context.getBean("order");

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Product: " + order.getProductName());
        System.out.println("Customer ID: " + order.getCustomer().getCustomerId());
        System.out.println("Customer Name: " + order.getCustomer().getCustomerName());
        System.out.println("City: " + order.getCustomer().getAddress().getCity());
        System.out.println("State: " + order.getCustomer().getAddress().getState());

        context.close();
    }
}
