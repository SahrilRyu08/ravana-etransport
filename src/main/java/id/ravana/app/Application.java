package id.ravana.app;
import org.springframework.boot.SpringApplication; import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
@SpringBootApplication
@RestController
class Application {
  @GetMapping("/health") String health(){ return "ok"; }
  public static void main(String[] args){ SpringApplication.run(Application.class, args); }
}
