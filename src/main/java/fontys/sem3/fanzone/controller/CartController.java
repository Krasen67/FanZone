package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.cartdto.AddToCartRequest;
import fontys.sem3.fanzone.domain.cartdto.AddToCartResponse;
import fontys.sem3.fanzone.domain.cartdto.GetCartItemsByUserIdResponse;
import fontys.sem3.fanzone.domain.cartdto.RemoveFromCartRequest;
import fontys.sem3.fanzone.logiclayer.cartucs.AddToCartUseCase;
import fontys.sem3.fanzone.logiclayer.cartucs.GetCartItemsByUserIdUseCase;
import fontys.sem3.fanzone.logiclayer.cartucs.RemoveItemFromCartUseCase;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("cart")
@RolesAllowed("CUSTOMER")
@AllArgsConstructor
public class CartController {
    private final AddToCartUseCase addToCartUseCase;
    private final RemoveItemFromCartUseCase removeItemFromCartUseCase;
    private final GetCartItemsByUserIdUseCase getCartItemsByUserIdUseCase;

    @GetMapping("/{userId}")
    public ResponseEntity<GetCartItemsByUserIdResponse> getCartItemsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(getCartItemsByUserIdUseCase.getCartItemsByUserId(userId));
    }
    @PostMapping
    public ResponseEntity<AddToCartResponse> addItemToCart(@RequestBody @Valid AddToCartRequest addToCartRequest) {
        AddToCartResponse response  = addToCartUseCase.addItemToCart(addToCartRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @DeleteMapping
    public ResponseEntity<Void> removeItemFromCart(@RequestBody @Valid RemoveFromCartRequest request) {
        removeItemFromCartUseCase.removeItemFromCart(request);
        return ResponseEntity.noContent().build();
    }
}
