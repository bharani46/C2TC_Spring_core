package com.tnsif.SampleSpring;
import org.springframework.context.*;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext var = new ClassPathXmlApplicationContext("ApplicationContext.xml"); 
        customer c1=var.getBean("customer1", customer.class);
        c1.order();
        
    }
}