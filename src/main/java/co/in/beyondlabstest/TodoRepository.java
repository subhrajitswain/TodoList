package co.in.beyondlabstest;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository extends JpaRepository<Todo,Long>{

    Iterable<Todo> findAllByUserId(String userId);
}
