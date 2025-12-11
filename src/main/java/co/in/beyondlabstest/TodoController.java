package co.in.beyondlabstest;


import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@RequestMapping("/api/todos")
@RequiredArgsConstructor
@RestController
public class TodoController {

    private final TodoRepository todoRepository;

    @PostMapping
    public Todo createTodo(@RequestBody Todo todo, Authentication auth) {
        String userId = auth.getName();
        todo.setUserId(userId);
        return todoRepository.save(todo);
    }

    @GetMapping("/me")
    public Iterable<Todo> getMyTodos(Authentication auth) {
        String userId = auth.getName();
        return todoRepository.findAllByUserId(userId);
    }

    @GetMapping("/user/{userId}")
    public Iterable<Todo> getUserTodos(@PathVariable String userId, Authentication auth) {
        if (isAdmin(auth)) {
            throw new RuntimeException("Only ADMIN can view others' todos");
        }
        return todoRepository.findAllByUserId(userId);
    }

    @PatchMapping("/{id}/status")
    public ResponseDTO patchTodo(@PathVariable Long id, @RequestBody Todo req, Authentication auth) {

        Optional<Todo> isTodo = todoRepository.findById(id);
        ResponseDTO response = new ResponseDTO();

        if (isTodo.isEmpty()) {
            response.setError("Id not found");
            response.setMessage("Id not found");
            return response;
        }

        Todo existing = isTodo.get();
        if (isAdmin(auth) && !existing.getUserId().equals(auth.getName())) {
            response.setError("Forbidden");
            response.setMessage("You cannot update another user's Todo");
            return response;
        }
        existing.setStatus(req.getStatus());
        existing.setUpdatedAt(new java.util.Date());

        todoRepository.save(existing);

        response.setMessage("Successfully updated");
        return response;
    }

    private boolean isAdmin(Authentication auth) {
        return auth.getAuthorities().stream()
                .noneMatch(a -> a.getAuthority().equals("ADMIN"));
    }
}
