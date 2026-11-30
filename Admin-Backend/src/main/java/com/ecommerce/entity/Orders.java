package com.ecommerce.entity;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity 
@Table(name="Orders")
public class Orders {
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id 
    private Long id;
    private String order_number;
    private String customer_name;
    private String customer_email;
    private String shipping_address;
    private BigDecimal total_amount;
    private String payment_method;
    private String payment_status;
    private String order_status;
    private LocalDateTime order_date;
    @OneToMany(mappedBy="order")
    private List<OrderItems> OrderItems;
     public Orders()
    {

    }
    public Orders(Long id, String order_number, String customer_name, String customer_email, String shipping_address,
            BigDecimal total_amount, String payment_method, String payment_status, String order_status,
            LocalDateTime order_date) {
        this.id = id;
        this.order_number = order_number;
        this.customer_name = customer_name;
        this.customer_email = customer_email;
        this.shipping_address = shipping_address;
        this.total_amount = total_amount;
        this.payment_method = payment_method;
        this.payment_status = payment_status;
        this.order_status = order_status;
        this.order_date = order_date;
    }
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getOrder_number() {
        return order_number;
    }
    public void setOrder_number(String order_number) {
        this.order_number = order_number;
    }
    public String getCustomer_name() {
        return customer_name;
    }
    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }
    public String getCustomer_email() {
        return customer_email;
    }
    public void setCustomer_email(String customer_email) {
        this.customer_email = customer_email;
    }
    public String getShipping_address() {
        return shipping_address;
    }
    public void setShipping_address(String shipping_address) {
        this.shipping_address = shipping_address;
    }
    public BigDecimal getTotal_amount() {
        return total_amount;
    }
    public void setTotal_amount(BigDecimal total_amount) {
        this.total_amount = total_amount;
    }
    public String getPayment_method() {
        return payment_method;
    }
    public void setPayment_method(String payment_method) {
        this.payment_method = payment_method;
    }
    public String getPayment_status() {
        return payment_status;
    }
    public void setPayment_status(String payment_status) {
        this.payment_status = payment_status;
    }
    public String getOrder_status() {
        return order_status;
    }
    public void setOrder_status(String order_status) {
        this.order_status = order_status;
    }
    public LocalDateTime getOrder_date() {
        return order_date;
    }
    public void setOrder_date(LocalDateTime order_date) {
        this.order_date = order_date;
    }
}