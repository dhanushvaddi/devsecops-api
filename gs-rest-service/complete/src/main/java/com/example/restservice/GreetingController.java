package com.example.restservice;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/users")
public class GreetingController {

    private Map<Long, Greeting> users = new HashMap<>();
    private AtomicLong counter = new AtomicLong();

    // GET → Fetch All
    @GetMapping
    public Collection<Greeting> getAllUsers() {
        return users.values();
    }

    // GET → Fetch One
    @GetMapping("/{id}")
    public Greeting getUser(@PathVariable Long id) {
        return users.get(id);
    }

    // POST → Create
    @PostMapping
    public Greeting createUser(@RequestBody Greeting user) {
        long id = counter.incrementAndGet();
        user.setId(id);
        users.put(id, user);
        return user;
    }

    // PUT → Update
    @PutMapping("/{id}")
    public Greeting updateUser(@PathVariable Long id, @RequestBody Greeting user) {
        user.setId(id);
        users.put(id, user);
        return user;
    }

    // DELETE → Remove
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        users.remove(id);
        return "User deleted with id " + id;
    }
}
