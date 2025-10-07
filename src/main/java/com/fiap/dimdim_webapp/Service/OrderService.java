package com.fiap.dimdim_webapp.Service;

import com.fiap.dimdim_webapp.Model.Client;
import com.fiap.dimdim_webapp.Model.Order;
import com.fiap.dimdim_webapp.Repository.ClientRepository;
import com.fiap.dimdim_webapp.Repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;

    public OrderService(OrderRepository orderRepository, ClientRepository clientRepository) {
        this.orderRepository = orderRepository;
        this.clientRepository = clientRepository;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Integer id) {
        return orderRepository.findById(id).orElseThrow(() -> new NotFoundException("Order not found"));
    }

    public Order create(Order order, Integer clientId) {
        Client client = clientRepository.findById(clientId).orElseThrow(() -> new NotFoundException("Client not found"));
        order.setId(null);
        order.setClient(client);
        return orderRepository.save(order);
    }

    public Order update(Integer id, Order order, Integer clientId) {
        Order existing = findById(id);
        Client client = clientRepository.findById(clientId).orElseThrow(() -> new NotFoundException("Client not found"));
        existing.setProduct(order.getProduct());
        existing.setQuantity(order.getQuantity());
        existing.setPrice(order.getPrice());
        existing.setClient(client);
        return orderRepository.save(existing);
    }

    public void delete(Integer id) {
        Order existing = findById(id);
        orderRepository.delete(existing);
    }
}