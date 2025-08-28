    package com.blakie.Hibernate.Controllers;

    import com.blakie.Hibernate.Models.Admin;
    import com.blakie.Hibernate.Models.Customer;
    import com.blakie.Hibernate.Models.User;
    import com.blakie.Hibernate.Repository.UserRepository;
    import jdk.dynalink.linker.LinkerServices;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    @RequestMapping("/Users")
    public class UserController {
        @Autowired
        private UserRepository userRepository;

        @PostMapping("/admin")
        public User createAdmin(@RequestBody Admin admin){
            return userRepository.save(admin);
        }

        @PostMapping("/Customer")
        public User creatcustomer(@RequestBody Customer customer){
            return userRepository.save(customer);
        }

        @GetMapping
        public List<User> getAllusers(){
            return userRepository.findAll();
        }


    }
