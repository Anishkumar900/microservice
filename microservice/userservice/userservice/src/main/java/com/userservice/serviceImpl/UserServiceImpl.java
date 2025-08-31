package com.userservice.serviceImpl;

import com.userservice.exception.UserNotFoundException;
import com.userservice.model.Rating;
import com.userservice.model.User;
import com.userservice.repository.UserRepository;
import com.userservice.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RestTemplate restTemplate;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        ArrayList obj = restTemplate.getForEntity("http://RATINGSERVICE/rating/user/"+id, ArrayList.class).getBody();
        System.out.println(obj);

        User user = userRepository.findById(id).orElseThrow(()->new UserNotFoundException("user Not found"));
        user.setRatings(obj);
        return user;
    }
}
