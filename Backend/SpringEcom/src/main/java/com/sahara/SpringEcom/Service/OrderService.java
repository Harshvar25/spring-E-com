package com.sahara.SpringEcom.Service;

import com.sahara.SpringEcom.Entity.Dto.OrderItemRequest;
import com.sahara.SpringEcom.Entity.Dto.OrderItemResponse;
import com.sahara.SpringEcom.Entity.Dto.OrderRequest;
import com.sahara.SpringEcom.Entity.Dto.OrderResponse;
import com.sahara.SpringEcom.Entity.OrderItem;
import com.sahara.SpringEcom.Entity.Orders;
import com.sahara.SpringEcom.Entity.Product;
import com.sahara.SpringEcom.Repo.OrderRepo;
import com.sahara.SpringEcom.Repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private OrderRepo orderRepo;

    @Transactional // ⬅️ CRITICAL: Ensures Atomicity (All or Nothing)
    public OrderResponse placeOrder(OrderRequest orderRequest) {
        // Use the renamed entity (e.g., CustomerOrder)
        Orders orders = new Orders();

        // 1. Set Order Metadata
        String orderId = "ORD" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        orders.setOrderId(orderId);
        orders.setCustomerName(orderRequest.customerName());
        orders.setEmail(orderRequest.email());
        orders.setStatus("PLACED"); // Consistent status case
        orders.setOrderDate(LocalDate.now());

        List<OrderItem> orderItems = new ArrayList<>();

        // Use a list to track products to be saved *after* validation
        List<Product> productsToUpdate = new ArrayList<>();

        // 2. Process Order Items, Validate Inventory, and Prepare Updates
        for (OrderItemRequest itemRequest : orderRequest.items()) {
            // Find Product
            Product product = productRepo.findById(itemRequest.productId())
                    // Use more specific exception for better error handling
                    .orElseThrow(() -> new RuntimeException("Product with ID " + itemRequest.productId() + " not found."));

            int requestedQuantity = itemRequest.quantity();

            // Inventory Check (Validation)
            if (product.getStockQuantity() < requestedQuantity) {
                // Throw an exception to trigger transaction rollback
                throw new RuntimeException("Insufficient stock for product " + product.getName() +
                        ". Available: " + product.getStockQuantity() +
                        ", Requested: " + requestedQuantity);
            }

            // 3. Prepare Inventory Update
            product.setStockQuantity(product.getStockQuantity() - requestedQuantity);
            productsToUpdate.add(product); // Add to a list instead of saving immediately

            // 4. Build OrderItem
            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(requestedQuantity));

            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .quantity(requestedQuantity)
                    .totalPrice(itemTotal)
                    .order(orders) // Set the relationship
                    .build();

            orderItems.add(orderItem);
        }

        // 5. Final Save Operations (All or Nothing)
        orders.setOrderItems(orderItems);

        // 5a. Save all updated products in a batch (more efficient than N saves)
        productRepo.saveAll(productsToUpdate);

        // 5b. Save the entire order (this will also save OrderItems via cascade)
        Orders savedOrder = orderRepo.save(orders);

        // 6. Build Response DTO (can be extracted to a private helper method)
        List<OrderItemResponse> itemResponses = savedOrder.getOrderItems().stream()
                .map(item -> new OrderItemResponse(
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getTotalPrice()))
                .toList(); // Using streams for a cleaner DTO mapping

        return new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                itemResponses
        );
    }

    public List<OrderResponse> getAllOrderResponses() {
        List<Orders> orders = orderRepo.findAll();
        List<OrderResponse> orderResponses = new ArrayList<>();

        for(Orders orders1 : orders){

            List<OrderItemResponse> itemResponses = new ArrayList<>();

            for(OrderItem item : orders1.getOrderItems()){
                OrderItemResponse orderItemResponse = new OrderItemResponse(
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getTotalPrice()
                );
                itemResponses.add(orderItemResponse);
            }

            OrderResponse orderResponse = new OrderResponse(
                    orders1.getOrderId(),
                    orders1.getCustomerName(),
                    orders1.getEmail(),
                    orders1.getStatus(),
                    orders1.getOrderDate(),
                    itemResponses
            );
            orderResponses.add(orderResponse);
        }
        return orderResponses;
    }
}
