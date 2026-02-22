package com.oceanview.ocean_view_resort.service;

import com.oceanview.ocean_view_resort.model.User;
import com.oceanview.ocean_view_resort.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


class CustomUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CustomUserDetailsService userDetailsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

 
    @Test
    void testLoadUserByUsername_Success() {
   
        User mockUser = new User();
        mockUser.setUserId(1L);
        mockUser.setUsername("admin");
        mockUser.setPassword("admin123");
        mockUser.setRole("ADMIN");

        when(userRepository.findByUsername("admin"))
            .thenReturn(Optional.of(mockUser));

       
        UserDetails userDetails =
            userDetailsService.loadUserByUsername("admin");

      
        assertNotNull(userDetails, "UserDetails should not be null");
        assertEquals("admin", userDetails.getUsername(),
            "Username should match");
        assertTrue(userDetails.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ADMIN")),
            "User should have ADMIN authority");

     
        verify(userRepository, times(1)).findByUsername("admin");
    }

   
    @Test
    void testLoadUserByUsername_UserNotFound() {
        
        when(userRepository.findByUsername("nonexistent"))
            .thenReturn(Optional.empty());

     
        assertThrows(UsernameNotFoundException.class, () -> {
            userDetailsService.loadUserByUsername("nonexistent");
        }, "Should throw UsernameNotFoundException for invalid user");

        verify(userRepository, times(1)).findByUsername("nonexistent");
    }

   
    
    @Test
    void testLoadReceptionistUser() {
        
        User receptionist = new User();
        receptionist.setUserId(2L);
        receptionist.setUsername("receptionist1");
        receptionist.setPassword("recep123");
        receptionist.setRole("RECEPTIONIST");

        when(userRepository.findByUsername("receptionist1"))
            .thenReturn(Optional.of(receptionist));

        UserDetails userDetails =
            userDetailsService.loadUserByUsername("receptionist1");

  
        assertNotNull(userDetails);
        assertEquals("receptionist1", userDetails.getUsername());
        assertTrue(userDetails.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("RECEPTIONIST")),
            "User should have RECEPTIONIST authority");
    }

 
    @Test
    void testLoadManagerUser() {
  
        User manager = new User();
        manager.setUserId(3L);
        manager.setUsername("manager1");
        manager.setPassword("manager123");
        manager.setRole("MANAGER");

        when(userRepository.findByUsername("manager1"))
            .thenReturn(Optional.of(manager));

        UserDetails userDetails =
            userDetailsService.loadUserByUsername("manager1");

  
        assertNotNull(userDetails);
        assertEquals("manager1", userDetails.getUsername());
        assertTrue(userDetails.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("MANAGER")),
            "User should have MANAGER authority");
    }

    
    //Test Password is Loaded Correctly

    @Test
    void testPasswordIsLoadedCorrectly() {
     
        User mockUser = new User();
        mockUser.setUserId(1L);
        mockUser.setUsername("testuser");
        mockUser.setPassword("testpass123");
        mockUser.setRole("ADMIN");

        when(userRepository.findByUsername("testuser"))
            .thenReturn(Optional.of(mockUser));

  
        UserDetails userDetails =
            userDetailsService.loadUserByUsername("testuser");

      
        assertEquals("testpass123", userDetails.getPassword(),
            "Password should be loaded correctly");
    }

  
    @Test
    void testCaseSensitiveUsername() {
       
        User mockUser = new User();
        mockUser.setUsername("Admin");  // Capital A
        mockUser.setPassword("pass");
        mockUser.setRole("ADMIN");

        when(userRepository.findByUsername("Admin"))
            .thenReturn(Optional.of(mockUser));
        when(userRepository.findByUsername("admin"))
            .thenReturn(Optional.empty());

      
        UserDetails found = userDetailsService.loadUserByUsername("Admin");
        assertNotNull(found);

      
        assertThrows(UsernameNotFoundException.class, () -> {
            userDetailsService.loadUserByUsername("admin");
        });
    }
}
