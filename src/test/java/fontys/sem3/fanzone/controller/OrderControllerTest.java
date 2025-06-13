package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.cartdto.AddToCartRequest;
import fontys.sem3.fanzone.domain.cartdto.AddToCartResponse;
import fontys.sem3.fanzone.domain.orderdto.AddOrderItemRequest;
import fontys.sem3.fanzone.domain.orderdto.AddOrderRequest;
import fontys.sem3.fanzone.domain.orderdto.AddOrderResponse;
import fontys.sem3.fanzone.logiclayer.cartucs.AddToCartUseCase;
import fontys.sem3.fanzone.logiclayer.cartucs.GetCartItemsByUserIdUseCase;
import fontys.sem3.fanzone.logiclayer.cartucs.RemoveItemFromCartUseCase;
import fontys.sem3.fanzone.logiclayer.orderucs.AddOrderUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {"JWT_SECRET=your-test-secret-key-1234567890"})
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtTokenService jwtTokenService;

    @MockBean
    private AddOrderUseCase addOrderUseCase;

    @Test
    void addToCartUseCase() throws Exception {

        AddOrderItemRequest orderItemRequest = AddOrderItemRequest.builder()
                .ticketId(1L)
                .build();

        // Arrange
        AddOrderRequest request = AddOrderRequest.builder()
                .userId(1L)
                .orderedItems(List.of(orderItemRequest))
                .build();

        AddOrderResponse response = AddOrderResponse.builder()
                .orderId(1L)
                .build();

        String token = jwtTokenService.generateAccessToken(1L, "CUSTOMER");

        when(addOrderUseCase.addOrder(request)).thenReturn(response);

        mockMvc.perform(post("/order")
                        .header("Authorization", "Bearer " + token)
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                          "userId": 1,
                          "orderedItems": [
                            {
                              "ticketId": 1
                            }
                          ]
                        }
                    """))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                  "orderId": 1
                }
            """));

        // Verify
        verify(addOrderUseCase).addOrder(request);
    }
}