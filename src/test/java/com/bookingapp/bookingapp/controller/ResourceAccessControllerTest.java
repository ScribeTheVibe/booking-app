package com.bookingapp.bookingapp.controller;

import com.bookingapp.bookingapp.config.JwtAuthConverter;
import com.bookingapp.bookingapp.config.JwtConfig;
import com.bookingapp.bookingapp.config.SecurityConfig;
import com.bookingapp.bookingapp.entity.BookableResource;
import com.bookingapp.bookingapp.entity.ResourceStatusFilter;
import com.bookingapp.bookingapp.entity.ResourceType;
import com.bookingapp.bookingapp.service.ResourceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ResourceAccessController.class)
@Import({SecurityConfig.class, JwtConfig.class})
class ResourceAccessControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private ResourceService resourceService;

    @MockitoBean
    private JwtDecoder jwtDecoder;

    @MockitoBean
    private JwtEncoder jwtEncoder;

    @MockitoBean
    private JwtAuthConverter jwtAuthConverter;

    @Test
    void authenticatedUserCanListActiveResources() throws Exception {
        var resource = new BookableResource(
                "Adult Pass", "Full-day access", ResourceType.TICKET, new BigDecimal("25.00"), 100);
        when(resourceService.findResources(ResourceStatusFilter.ACTIVE)).thenReturn(List.of(resource));

        mvc.perform(get("/api/resources").with(user("customer")))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        [{"name":"Adult Pass","description":"Full-day access","type":"TICKET",
                          "unitPrice":25.00,"totalCapacity":100}]
                        """))
                .andExpect(jsonPath("$[0].active").doesNotExist())
                .andExpect(jsonPath("$[0].version").doesNotExist());

        verify(resourceService).findResources(ResourceStatusFilter.ACTIVE);
    }
}