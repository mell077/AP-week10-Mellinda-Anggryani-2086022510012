package comexample.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerMain {

    @GetMapping("/main")
    public String index() {
        return "index";
    }

    @GetMapping("/book/{id}")
    public String bookDetail(@PathVariable int id) {
        return "bookdetail";
    }

    @GetMapping("/booklist")
    public String booklist() {
        return "booklist";
    }
}