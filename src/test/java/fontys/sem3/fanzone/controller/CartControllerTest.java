package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.cartdto.AddToCartRequest;
import fontys.sem3.fanzone.domain.cartdto.AddToCartResponse;
import fontys.sem3.fanzone.domain.cartdto.GetCartItemsByUserIdResponse;
import fontys.sem3.fanzone.domain.domainclasses.*;
import fontys.sem3.fanzone.logiclayer.cartucs.AddToCartUseCase;
import fontys.sem3.fanzone.logiclayer.cartucs.GetCartItemsByUserIdUseCase;
import fontys.sem3.fanzone.logiclayer.cartucs.RemoveItemFromCartUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;


@ExtendWith(MockitoExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {"JWT_SECRET=your-test-secret-key-1234567890"})
class CartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AddToCartUseCase addToCartUseCase;

    @MockBean
    private RemoveItemFromCartUseCase removeItemFromCartUseCase;

    @MockBean
    private GetCartItemsByUserIdUseCase getCartItemsByUserIdUseCase;

    @Autowired
    private JwtTokenService jwtTokenService;

    @Test
    void addToCartUseCase() throws Exception {

        // Arrange
        AddToCartRequest request = AddToCartRequest.builder()
                .userId(1L)
                .ticketId(1L)
                .build();

        AddToCartResponse response = AddToCartResponse.builder()
                .cartItemId(1L)
                .build();

        String token = jwtTokenService.generateAccessToken(1L, "CUSTOMER");

        when(addToCartUseCase.addItemToCart(request)).thenReturn(response);

        mockMvc.perform(post("/cart")
                        .header("Authorization", "Bearer " + token)
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                          "userId": 1,
                          "ticketId": 1
                        }
                    """))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                  "cartItemId": 1
                }
            """));

        // Verify
        verify(addToCartUseCase).addItemToCart(request);
        verifyNoInteractions(removeItemFromCartUseCase);
        verifyNoInteractions(getCartItemsByUserIdUseCase);
    }

    @Test
    void getCartItemsByUserId() throws Exception {

        // Arrange
        User user = User.builder()
                .id(1L)
                .username("test")
                .password("test")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        Stadium homeStadium = Stadium.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        Stadium awayStadium = Stadium.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        Team homeTeamEntity=Team.builder()
                .id(1L)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        Team awayTeamEntity=Team.builder()
                .id(2L)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        Match match = Match.builder()
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamEntity)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))                 .stadium(homeStadium)
                .build();

        Seat seatEntity = Seat.builder()
                .id(1L)
                .label("label")
                .isAvailable(true)
                .matchId(match.getId())
                .seatSection(SeatSection.EAST)
                .build();

        Ticket ticket = Ticket.builder()
                .id(1L)
                .price(30)
                .seat(seatEntity)
                .match(match)
                .build();

        CartItem cartItem = CartItem.builder()
                .id(1L)
                .user(user)
                .ticket(ticket)
                .build();

        GetCartItemsByUserIdResponse response = GetCartItemsByUserIdResponse.builder()
                .cartItems(List.of(cartItem))
                .build();

        String token = jwtTokenService.generateAccessToken(1L, "CUSTOMER");

        when(getCartItemsByUserIdUseCase.getCartItemsByUserId(user.getId())).thenReturn(response);

        mockMvc.perform(get("/cart/" + user.getId())
                        .header("Authorization", "Bearer " + token)
                        .contentType(APPLICATION_JSON_VALUE))
                .andDo(print())
                .andExpect(status().isOk())  // Changed from isCreated() to isOk()
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                  "cartItems": [
                    {
                      "id": 1,
                      "ticket": {
                        "id": 1,
                        "price": 30,
                        "seat": {
                          "id": 1,
                          "label": "label",
                          "available": true,
                          "matchId": 0,
                          "seatSection": "EAST"
                        },
                        "match": {
                          "awayTeam": {
                            "id": 2,
                            "name": "PSV",
                            "abbreviation": "PSV",
                            "yearFormed": 1234,
                            "logoURL": "http/asd",
                            "stadium": {
                              "id": 1,
                              "name": "Stadium",
                              "location": "London",
                              "capacity": 1234
                            }
                          },
                          "homeTeam": {
                            "id": 1,
                            "name": "Barcelona",
                            "abbreviation": "BAR",
                            "yearFormed": 1234,
                            "logoURL": "http/asd",
                            "stadium": {
                              "id": 1,
                              "name": "Stadium",
                              "location": "London",
                              "capacity": 1234
                            }
                          },
                          "dateAndTime": "2025-07-01T15:30:00",
                          "stadium": {
                            "id": 1,
                            "name": "Stadium",
                            "location": "London",
                            "capacity": 1234
                          }
                        }
                      },
                      "user": {
                        "id": 1,
                        "username": "test",
                        "password": "test",
                        "role": "CUSTOMER",
                        "active": true
                      }
                    }
                  ]
                }
                """));

        // Verify
        verify(getCartItemsByUserIdUseCase).getCartItemsByUserId(user.getId());
        verifyNoInteractions(removeItemFromCartUseCase);
        verifyNoInteractions(addToCartUseCase);
    }

}