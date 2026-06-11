package nl.inholland.exam.enes_veli_yigit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import nl.inholland.exam.enes_veli_yigit.dto.RideRequest;
import nl.inholland.exam.enes_veli_yigit.dto.RideResponse;
import nl.inholland.exam.enes_veli_yigit.exception.RideValidationException;
import nl.inholland.exam.enes_veli_yigit.model.RideStatus;
import nl.inholland.exam.enes_veli_yigit.service.RideService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
class RideControllerTest {

    @Autowired
    private WebApplicationContext context;

    @MockitoBean
    private RideService rideService;

    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void createRide_whenValid_shouldReturn201() throws Exception {
        // Arrange
        RideRequest request = new RideRequest();
        request.setPickupLocation("Amsterdam");
        request.setDropoffLocation("Utrecht");
        request.setTaxiId(1L);
        request.setPickupDateTime(LocalDateTime.now().plusDays(1));
        request.setStatus(RideStatus.REQUESTED);

        RideResponse response = new RideResponse(
                1L, "Amsterdam", "Utrecht",
                request.getPickupDateTime(), null, RideStatus.REQUESTED
        );

        when(rideService.createRide(any())).thenReturn(response);

        // Act & Assert
        mockMvc.perform(post("/rides")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.pickupLocation").value("Amsterdam"))
                .andExpect(jsonPath("$.status").value("REQUESTED"));
    }

    @Test
    void createRide_whenValidationFails_shouldReturn400() throws Exception {
        // Arrange
        RideRequest request = new RideRequest();
        request.setPickupLocation("Amsterdam");
        request.setDropoffLocation("Utrecht");
        request.setTaxiId(1L);
        request.setPickupDateTime(LocalDateTime.now().plusDays(1));
        request.setStatus(RideStatus.REQUESTED);

        when(rideService.createRide(any()))
                .thenThrow(new RideValidationException("Taxi has no driver assigned"));

        // Act & Assert
        mockMvc.perform(post("/rides")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}