package com.ot.restaurant.processes;

import com.ot.restaurant.ApplicationContext;
import com.ot.restaurant.constants.Status;
import com.ot.restaurant.entities.Order;
import com.ot.restaurant.repositories.OrderRepository;
import java.util.List;
import java.util.Optional;

public class OrderReceiverProcess extends AbstractOrderProcess {

  public OrderReceiverProcess() {}

  public OrderReceiverProcess(
      Thread thread, ProcessorConfig processorConfig, ApplicationContext applicationContext) {
    super(thread, processorConfig, applicationContext);
  }

  @Override
  protected void process() throws Exception {
    final var orderRepository =
        Optional.ofNullable(
                (OrderRepository<Order>) applicationContext.getIoc().resolve("orderRepository"))
            .orElseThrow(() -> new IllegalStateException("Not orderRepository founded"));
    Optional.ofNullable(orderRepository.findAll()).stream()
        .flatMap(List::stream)
        .filter(order -> order.getStatus() == Status.ACTIVE)
        .findFirst()
        .ifPresent(order -> order.setStatus(Status.ORDERED));
  }
}
