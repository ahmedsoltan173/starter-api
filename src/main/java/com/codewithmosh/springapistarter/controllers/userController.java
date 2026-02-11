package com.codewithmosh.springapistarter.controllers;

import com.codewithmosh.springapistarter.dtos.UserDto;
import com.codewithmosh.springapistarter.entities.User;
import com.codewithmosh.springapistarter.mappers.Usermapper;
import com.codewithmosh.springapistarter.repositories.UserRepository;
import jakarta.websocket.server.PathParam;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class userController {
    private final UserRepository userRepository;
    private final Usermapper usermapper;
    @GetMapping

    public Iterable<UserDto> getAllUsers(
            @RequestParam(required = false,defaultValue = "") String sort
    ){
       //validation
        if(!Set.of("name","email").contains(sort))
             sort="name";

        return userRepository.findAll(Sort.by(sort).ascending())
                .stream()
                .map(usermapper::toDto)
                .toList();
    }
//    @GetMapping("/{id}")
//    public User getUser(@PathVariable long id){
//        return userRepository.findById(id).orElse(null);
//    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable long id){
        var user = userRepository.findById(id).orElse(null);
        if(user == null){
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            return ResponseEntity.notFound().build();
        }
//        return ResponseEntity.ok(new UserDto(user.getId(), user.getName(), user.getEmail()));

        return ResponseEntity.ok(usermapper.toDto(user));
    }
}
