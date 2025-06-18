package fontys.sem3.fanzone.controller;


import fontys.sem3.fanzone.domain.orderdto.AddOrderRequest;
import fontys.sem3.fanzone.domain.orderdto.AddOrderResponse;
import fontys.sem3.fanzone.logiclayer.orderucs.AddOrderUseCase;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@AllArgsConstructor
@RolesAllowed("CUSTOMER")
@RequestMapping("/order")
public class OrderController {

    private AddOrderUseCase addOrderUseCase;

    @PostMapping
    public ResponseEntity<AddOrderResponse> addOrder(@RequestBody @Valid AddOrderRequest addOrderRequest, Principal principal // Get authenticated user from JWT
    ) {
        Long userId = Long.parseLong(principal.getName()); // Extract from token
        AddOrderResponse response = addOrderUseCase.addOrder(userId, addOrderRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
