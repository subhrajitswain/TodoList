package co.in.beyondlabstest;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@RequestMapping("/api/todos")
@RequiredArgsConstructor
@RestController
public class TodoController {

    private final TodoRepository todoRepository;

    @PostMapping
    public Todo createTodo(@RequestBody Todo todo){
        return todoRepository.save(todo);
    }

    @GetMapping("/me")
    public  Todo getTodo(@RequestParam String userId){
        return todoRepository.findByUserId(userId);
    }

    @GetMapping("user/{userId}")
    public Todo getToUser(@RequestParam String userId){
       return todoRepository.findByUserId(userId);
    }

    @PatchMapping("/{id}/status")
    public ResponseDTO patchTodo(@PathVariable Long id, @RequestBody Todo todo){
        Optional<Todo> todo1 = todoRepository.findById(id);
        ResponseDTO responseDTO = new ResponseDTO();
        if (todo1.isEmpty()){
            responseDTO.setError("Id not found");
            responseDTO.setMessage("Id not found");
            return responseDTO;
        }
        todoRepository.save(todo);
        responseDTO.setMessage("Successfully updated");
        return responseDTO;
    }
}
