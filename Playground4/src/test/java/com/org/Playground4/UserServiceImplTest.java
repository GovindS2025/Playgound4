package com.org.Playground4;

import com.org.Playground4.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserServiceImplTest {



    @Autowired
    private UserRepository userRepository;

    @Test
    public void testFindByUserName(){

        //assertEquals(4,2+2);

        assertNotNull(userRepository.findByUsername("ram"));
    }

}
